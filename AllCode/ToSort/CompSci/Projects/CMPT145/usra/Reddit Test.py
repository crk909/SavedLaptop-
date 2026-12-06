#Corbin Knipfel, crk909

import praw
from psaw import PushshiftAPI
import calendar
import time

reddit = praw.Reddit(client_id="kDk35zosLNq_rQ", client_secret="C2xgi73zV1hyVoc7SQyxRaU5W3A", password="pbrck616uv123z",user_agent="corbindevComment by /u/corbindev", username="corbindev")
api = PushshiftAPI(reddit)

# Edit these variables to change which subreddits and times to search

# List of subreddits to search
subs_search="AnimalCrossing"

# YYYY-MM-DD-hh-mm-ss to search back to invlusive (GMT)
cut_date="2020-05-31-07-00-00"
# Hour-month-day allow more specific time

# Date to include up to. Can leave empty or future time to get ip to current
start_date="2020-05-31-08-00-00"



"""
Purpose: Get all comments from the reddit post with the given submission ID
Return: Returns a list of strings containing all of the comments on a given post
"""
def readSubmission(sub_id):
    submission = reddit.submission(id=sub_id)

    # Get the title and selftext to check for keywords
    desc = submission.selftext
    title = submission.title
    print(title, "\n", desc)

    # Select depth limit based on number of comments in the post
    comment_num = submission.num_comments
    print(comment_num)
    if comment_num < 10000:
        depth_limit = None
    elif comment_num < 70000:
        depth_limit = 300
    else:
        depth_limit = 0

    # Prevents from removing the "more comments" sections, instead expanding them
    submission.comments.replace_more(limit=depth_limit)

    comment_array = []
    counter = 0

    for comment in submission.comments.list():
        print(comment.created_utc, comment.body)
        comment_array.append(comment.body)
        counter += 1

    return counter


def manualRead(sub_id):
    submission = reddit.submission(id = sub_id)
    submission.comments.replace_more(limit=300)
    count = 0
    comment_queue = []

    for x in submission.comments:
        print(x.body)
        count += 1
        comment_queue.append(x)

    while len(comment_queue) > 0:
        next_comment = comment_queue.pop(0)
        print(next_comment.body)
        comment_queue.extend(next_comment.replies)
        count += 1

    return count


def getTopLevel(sub_id):
    submission = reddit.submission(id= sub_id)
    submission.comments.replace_more(limit=0)

    return [x.id for x in submission.comments.list()]


"""
Returns list of the IDs of the posts found
Posts will be from between the start_date and cut_date in reverse chronological order
To get older posts, change start date on next call to time created of last returned post
"""
def get_post_IDS(given_sub, start_date, cut_date):
    post_ids = []
    x = list(api.search_submissions(after=cut_date,
                                    before=start_date,
                                    subreddit=given_sub,
                                    limit=1000))
    for i in x:
        post_ids.append(i.id)

    return post_ids


"""
Returns list of the times posts were created
"""
def get_post_times(given_sub, start_date, cut_date):
    post_times = []
    x = list(api.search_submissions(after=cut_date,
                                    before=start_date,
                                    subreddit=given_sub,
                                    limit=1000))
    for i in x:
        post_times.append(i.created_utc)

    return post_times


"""
Purpose: Convert the given times into UTC time format to use as cutoff point for getting posts
Returns: Float of the specified time
"""
def convert_date(given_date):
    time_ints = [int(x) for x in given_date.split("-")]
    return calendar.timegm(tuple(time_ints))


def posts_recurse(cut_date, subs):
    # Open file to get the ID of the last collected post
    g = open("lastID.txt", "r")
    last_post = g.read().strip()
    last_sub = reddit.submission(id=last_post)
    g.close()

    # Call collection of posts
    cutoff = convert_date(cut_date)
    look_before = last_sub.created_utc

    all_posts = get_post_IDS(subs, int(look_before), cutoff)
    last_post = all_posts[-1]

    # Update last file read
    g = open("lastID.txt", "w")
    g.write(last_post)
    g.close()

    # Put all collected posts into the id file
    f = open("testingReddit.txt", "a+")  #File to append the post IDs to
    for i in all_posts:
        f.write(i + "\n")
    f.close()

    print(last_post, last_sub.created_utc)


"""
Prints the time that the post was created (in UTC time)
"""
def get_sub_date(sub_id):
    submission = reddit.submission(id=sub_id)
    print(submission.created_utc, "  ", submission.id)


def dates_read_file(filename):
    dr = open(filename, "r")
    for line in dr:
        x = line.strip()
        get_sub_date(x)


def post_times(writeFile, given_subs, startTime, cutoff):
    next_set = get_post_times(given_subs, startTime, cutoff)

    if len(next_set) != 0:
        for i in next_set:
            writeFile.write(str(i) + "\n")
        startTime = int(next_set[-1])
        print(str(startTime))
        post_times(writeFile, given_subs, startTime, cutoff)


def posts_in_hour(given_subs, start_time):
    cut_time = start_time - 3600
    posts = get_post_times(given_subs, start_time, cut_time)
    if posts != 1000:
        return len(posts)
    else:
        start_time = int(posts[-1])
        return 1000 + posts_in_hour(given_subs, start_time)


def ids_in_hour(given_subs, start_time):
    cut_time = start_time - 3600
    posts = get_post_IDS(given_subs, start_time, cut_time)
    return posts



# Get the post times of specified reddit posts in the post period

# stime = time.perf_counter()
# testFile = open("TestingTimes.txt", "w")
# post_times(testFile, subs_search, convert_date(start_date), convert_date(cut_date))
# testFile.close()
# etime = time.perf_counter()
# print(etime - stime)




# Get the number of posts in a given time period, for each hour

# time_file = "AnimalCrossingTimesTEMPTEMP.txt"
# stime = time.perf_counter()
# time1 = convert_date(start_date)
# time2 = convert_date(cut_date)
# hour_counter = 23
# while time1 > time2:
    # j = open(time_file, "a+")
    # x = posts_in_hour(subs_search, time1)
    # print(hour_counter, x)
    # j.write(str(hour_counter) + " " + str(x) + "\n")
    # time1 = time1 - 3600
    # hour_counter -= 1
    # j.close()
    # if hour_counter < 0:
    #     hour_counter = 23
# etime = time.perf_counter()
# print(etime - stime)

# Read all of the comments in the posts (16.147 seconds)

stime = time.perf_counter()
h = open("AnimalCrossingTimesTEMPTEMP.txt", "r")
h = [line.strip() for line in h]
for i in h:
    readSubmission(i)
etime = time.perf_counter()
print(etime-stime)