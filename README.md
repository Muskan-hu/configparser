Suppose you are having an Configuration file like below,

Save the below content in a file 

'''' START '''''

Gateway
endpoint = https://xyz.in
certurl = https://cloud.internalportal.com
download loc =  /home/user/temp

CXO
endpont = http://internal.cxo.com
redirect url = 
broker = http://cxobroker.in
topic = test_cxo_topic, test_cxo_topic_1 

Order Service
broker = https://orbroker.in
topic = test_os_topic_1, test_os_topic_2

'''' END ''''

Your task:
-----------
1. Write a method which takes this config file path as a parameter and saves all section wise config details in-memory for efficient retrieval for server app. 
2. Create a simple springboot application having an API which takes section name and returns the details in JSON format.
Ex: If someone hits the API with "Order Service" as a param then it will return a jSON with broker and topic information as "https://orbroker.in" AND test_os_topic_1, test_os_topic_2 as array since there are multiple topic information.
3. Follow TDD approach and add unit-tests against your API.
4. Push your code in your GitHub profile.

