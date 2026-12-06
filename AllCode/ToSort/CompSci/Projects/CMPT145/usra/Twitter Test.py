import oauth2 as oauth
import json

CONSUMER_KEY = "IIkoSC5IUfZNZCRNXUPNg048P"
CONSUMER_SECRET = "UTiVJMVYlpZgaJSpDGYck2m5RK986Gh2QUiQ4scvkiRtQ6I1DJ"
ACCESS_KEY = "1260267045310001152-PdNyszV1ABsJSzRhtbGTh0r3gc4f9o"
ACCESS_SECRET = "IUTe91wsSizZTZwhJ0rvwKUlnQ0Yzx9IkeCJeZ85uxEIu"

consumer = oauth.Consumer(key=CONSUMER_KEY, secret=CONSUMER_SECRET)
access_token = oauth.Token(key=ACCESS_KEY, secret=ACCESS_SECRET)
client = oauth.Client(consumer, access_token)

#Make requests in here


