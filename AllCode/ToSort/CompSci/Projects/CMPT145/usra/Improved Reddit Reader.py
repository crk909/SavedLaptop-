import praw
from psaw import PushshiftAPI
import calendar
import time
import os


# ------------- SETTINGS ----------------
# Times to search between. YYYY-MM-DD-hh-mm-ss
# This is in GMT, so for Sask time the start of a day will be hour '06' for the start of a day
earlier_date = "2020-06-25-02-00-00"
later_date = "2020-07-01-09-00-00"

# Option to Separate data by days, and if so, what hour to use as the start of days
# Saskatchewan time during summer is -6, so the start of a day is at. New York for example is GMT-4, so 4 is the cutoff
output_days = True
cutoff_hour = 6

# Subreddit to collect from. Case sensitive, do not include /r/ in string
subreddit = "Madden"

# Name of file to collect comments into
# This will be created automatically, so it should not exist. If it does, it will be overwritten
output_folder = "CollectedComments"
output_file = "SubredditReader-DirectoryTest"


# ------------- APP & ACCOUNT ------------------
# Information for the app to be used
# Shouldn't be an issue to use the pre-created one for collection
reddit_client_id = "kDk35zosLNq_rQ"
reddit_client_secret = "C2xgi73zV1hyVoc7SQyxRaU5W3A"
reddit_user_agent = "corbindevComment by /u/corbindev"

# Requires a reddit account to access the API. If you don't have an account feel free to continue using this one
account_username = "corbindev"
account_password = "pbrck616uv123z"




"""
Purpose: Converts the given date to a time in UTC that can be used by the PRAW API
Pre-Conditions: given_date should be in standard YYYY-MM-DD-hh-mm-ss
Return: Float that is the epoch (unix) time corresponding to the given date
"""
def convert_date(given_date):
    time_ints = [int(x) for x in given_date.split("-")]
    return calendar.timegm(tuple(time_ints))


"""
Purpose: Write all of the comments on posts on given sub over the course of an hour proceeding the time passed in
Pre-conditions: File should be writable to, sub should be a valid subreddit with correct capitalization
Return: Tuple containing:
    the time in second the function took, as a float
    Number of comments successfully written to the file
    Total number of comments reported to be on the posts examined 
"""
def collect_interval(start_time, sub, write_file, time_interval):
    w = open(write_file, "a+")

    collection_start = time.perf_counter()
    comments_retrieved = 0
    total_comments = 0

    end_time = start_time - time_interval
    x = list(api.search_submissions(after=end_time,
                                    before=start_time,
                                    subreddit=sub,
                                    limit=1000))
    if len(x) >= 999:
        # This will only happen during very high activity on the biggest subs on reddit
        return (0,1000,0,0)


    for submission in x:
        comment_num = submission.num_comments
        total_comments += comment_num

        # These numbers are most efficient for different number of comments in a thread.
        # Should get nearly every comment from posts with < 10000 comments
        # Ones with larger amounts of comments will have a lot of their ocmments not collected
        depth_limit = 300
        if comment_num < 10000:
            depth_limit = None
        if comment_num > 70000:
            depth_limit = 0

        submission.comments.replace_more(limit=depth_limit)

        for i in submission.comments.list():
            comments_retrieved += 1
            try:
                comment_text = i.body.replace("\n", " ")
                w.write(comment_text.encode("ascii", "ignore").decode() + "\n")
            except:
                # Certain characters do not translate to ascii, so these comments are not stored
                comments_retrieved += -1

    collection_end = time.perf_counter()
    w.close()
    return collection_end - collection_start, len(x), comments_retrieved, total_comments


"""
Purpose: Call the collector function for every time period over the given time intervals
Pre-conditions: 
"""
def collect_period (first_time, second_time, subreddit, output_file):
    output_file += ".txt"
    # Checks to make sure that the file does not already exist
    if os.exists(output_file):
        print("Error: " + output_file + " already exists. Please change output_file to another name or delete old file")
        exit()
    current_time = first_time
    time_interval = 3600
    # Continue collecting over the time period
    while current_time > second_time:
        interval_cut = current_time - time_interval

        # Ensures that the call doesn't go beyond the time period
        if interval_cut < second_time:
            time_interval = current_time - second_time

        collection_info = collect_interval(current_time, subreddit, output_file, time_interval)
        if collection_info[1] == 1000:
            time_interval /= 2
        else:
            current_time -= time_interval
            log.write(str(collection_info) + "\n")


"""
Purpose: Collect all information from the time period, but separate it all by the day the submission was made  
    Will create files matching the filename specified in the settings, but with the date appended
    The date on them will match the hour cutoff above, so if using 6, each day will collect between midnight for GMT-6
"""
def collect_by_days(begin_time, cutoff_time, subreddit, output_file, day_cutoff):
    output_date_list = create_date_list()
    hours_in_first_day = find_first_day(day_cutoff, output_date_list)
    interval_start = begin_time
    interval_end = begin_time - ( 3600 * hours_in_first_day )
    while interval_start > cutoff_time:
        if cutoff_time > interval_end:
            interval_end = cutoff_time
        output_date_addition = '-'.join([str(x) for x in output_date_list])
        collect_period(interval_start, interval_end, subreddit, output_file + output_date_addition)
        output_date_list[2] -= 1
        if output_date_list[2] == 0:
            output_date_list = update_date(output_date_list)
        interval_start = interval_end
        interval_end -= 3600*24
        print("Day complete")


"""
Purpose: After being fed a list of dates, move it backwards to the last day of the previous month
Pre-conditions: date_list should contain Year, Month, and Day in the 3 elements, in that order
    - Should only be called when the Day counter reaches 0
Return: Will return an updated list of dates
"""
def update_date(date_list):
    date_list[1] -= 1
    if date_list[1] == 0:
        date_list[0] -= 1
        date_list[1] = 12
    if date_list[1] != 2:
        date_list[2] = days_of_month[date_list[1]]
    else:
        # Checks if leap year. Will become out of date after 2100
        if date_list[0] % 4 == 0:
            date_list[2] = 29
        else:
            date_list[2] = 28
    return date_list


"""
Purpose: Helps the main function know how long to collect for the first day period given the time zone
Return: Will return the amount of hours that should bring the collector to the first time period, and 
"""
def find_first_day(day_cutoff, date_list):
    hour_specifier = [int(x) for x in later_date.split('-')][3]

    # If the hour_specifier is greater, the first day will be that date
    if hour_specifier > day_cutoff:
        return hour_specifier - day_cutoff

    # If the hour_specifier is lesser, the first day would be the following date, due to the timezones
    else:
        date_list[2] -= 1
        return 24 + hour_specifier - day_cutoff


"""
Purpose: Creates a list of the dates. Will have Year, Month, Day in the respective indices
Pre-conditions: Should be in Year-Month-Day form, with the -hh-mm-ss being optional
Return: Will return a list with Year, Month, and Day in the 3 indices
"""
def create_date_list():
    return [int(x) for x in later_date.split("-")][:3]


# Dictionary with the number of days in each month
days_of_month = {1:31, 3:31, 4:30, 5:31, 6:30, 7:31, 8:31, 9:30, 10:31, 11:30, 12:31}

# Setup the PRAW and PSAW instances
reddit = praw.Reddit(client_id=reddit_client_id,
                     client_secret=reddit_client_secret,
                     password=account_password,
                     user_agent=reddit_user_agent,
                     username=account_username)
api = PushshiftAPI(reddit)

# Ensures that output directory exists or can be created, and makes it the working directory
if not os.path.exists(output_folder):
    os.mkdir(output_folder)
if not os.path.isdir(output_folder):
    print("Error: " + output_folder + "already exists, but is not a directory")
    exit()
os.chdir(output_folder)

# Create the files to write to
log_file = output_file + ".log"
log = open(log_file, "w")

begin_time = convert_date(later_date)
cutoff_time = convert_date(earlier_date)




# Call the functions that will collect the data
if output_days:
    collect_by_days(begin_time, cutoff_time, subreddit, output_file, cutoff_hour)
else:
    collect_period(begin_time, cutoff_time, subreddit, output_file)



