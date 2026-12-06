#Corbin Knipfel, crk909

import praw
from psaw import PushshiftAPI
import calendar
import time

reddit = praw.Reddit(client_id="kDk35zosLNq_rQ", client_secret="C2xgi73zV1hyVoc7SQyxRaU5W3A", password="pbrck616uv123z",user_agent="corbindevComment by /u/corbindev", username="corbindev")
api = PushshiftAPI(reddit)


def convert_date(given_date):
    time_ints = [int(x) for x in given_date.split("-")]
    return calendar.timegm(tuple(time_ints))


"""
Purpose: Write all of the comments on posts on given sub over the course of an hour proceeding the time passed in
Pre-conditions: File should be writable to, sub should be valid
Return: Tuple containing:
    the time in second the function took, as a float
    Number of comments successfully written to the file
    Total number of comments reported to be on the posts examined    
"""
def other_test(start_time, sub, write_file):
    w = open(write_file, "a+")

    stime = time.perf_counter()
    comments_retrieved = 0
    total_comments = 0

    time2 = start_time - 3600
    x = list(api.search_submissions(after=time2,
                                    before=start_time,
                                    subreddit=sub,
                                    limit=1000))
    if len(x) == 1000:
        print("OVER 1K POSTS IN THIS TIME PERIOD")
    for submission in x:
        comment_num = submission.num_comments
        total_comments += comment_num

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
                print(i.body)
                comments_retrieved += -1

    etime = time.perf_counter()
    w.close()
    return(etime-stime, len(x), comments_retrieved, total_comments)


# Edit these variables to change which subreddits and times to search

# List of subreddits to search
subs_search="AnimalCrossing"

# YYYY-MM-DD-hh-mm-ss to search back to invlusive (GMT)
cut_date="2020-03-04-04-00-00"
# Hour-month-day allow more specific time

# Date to include up to.
start_date="2020-06-02-04-00-00" # Go back to hour 04 afterwards

log_file = "Reddit/ACTimingLog2.txt"
log = open(log_file, "a+")
hour_time = convert_date(start_date)



for i in range(1):
    may_day = 1 - i
    hour_counter = 23
    while hour_counter >= 0:
        file_write = "Reddit/Comments/ACREDDITComments-06-" + str(may_day) + "-Hour"
        file_write += str(hour_counter) + ".txt"
        print("\n\n Beginning: " +file_write + "\n\n")

        x = other_test(hour_time, subs_search, file_write)
        print(x)
        log.write("June-" + str(may_day) + " Hour: " + str(hour_counter) + " " + str(x) + "\n")

        hour_counter += -1
        hour_time += -3600
