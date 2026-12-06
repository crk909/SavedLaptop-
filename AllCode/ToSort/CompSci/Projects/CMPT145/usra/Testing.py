import GetOldTweets3 as got

tweetCriteria = got.manager.TweetCriteria().setQuerySearch("#acnh quarantine")\
                                           .setLang("en")\
                                           .setSince("2020-03-19")\
                                           .setUntil("2020-05-27")\
                                           .setMaxTweets(1000)



tweets = got.manager.TweetManager.getTweets(tweetCriteria)

j = open("ACNHMatchesQuarantine.txt", "a")
for i in tweets:
    tweetText = i.text
    if("selling" in tweetText or "boxes" in tweetText):
        continue
    tweetString = str(i.date) + " " + str(i.id) + " " + i.text + "\n"
    print(tweetString)
    try:
        j.write(tweetString)
    except:
        print("COULD NOT WRITE THIS TO FILE")
j.close()