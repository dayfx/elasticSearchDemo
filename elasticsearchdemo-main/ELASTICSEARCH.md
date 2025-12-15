# Elasticsearch + KIBANA Guide

- [KIBANA Dashboard](http://localhost:5601/)

## Setup

**ATTENTION**: At the first time login - you may have to finish the setup

- Connect to Kibana-server: ```http://localhost:5601```
- When asked for the verification code, select "Configure manual" button
- Enter the URL of elasticsearch: ```http://elasic_search:9200/```
- Open in interactive shell into the kibana container: ```docker exec -it paperlessservices-kibanba-1 bash```
- Run ```kibana-verification-code``` and remember the verification-code
- Continue at the KIBANA Frontend, and enter the verification code there
- Kibana does some setup processing, and will finally open the dashboard

## CRUD-Operations 

- From the Management-category run the "Dev Tools" to get to know the Kibana/Elastiscearch API
[Console - Dev Tools - Elastic](http://localhost:5601/app/dev_tools#/console)

### 1. CREATE
Create some data inside a index (here "hello-elk" is used as index):

POST will index a document and create a new id
```
POST /hello-elk/_doc
{
  "hello":"world",
  "world":"world"
}
```
--> id: 82JTfYwBjxgd3hBrCFBY

PUT will index a document and use a defined id (here 1111)
```
PUT /hello-elk/_doc/1111
{
  "hello":"hello1111",
  "world":"world1111"
}
```


### 2. READ

Fetch a document by ID
```
GET /hello-elk/_doc/1111
```

Document not found:
```
GET /hello-elk/_doc/5555
```


Get multiple documents
```
GET /hello-elk/_mget
{
  "ids" : ["82JTfYwBjxgd3hBrCFBY", "1111"]
}
```

Get all documents
```
GET /hello-elk/_search
{
  "query": {
    "match_all": {}
  }
}
```

The following line returns only the info about the index
```
GET /hello-elk/
```


### 3. UPDATE

Update a document by ID
```
PUT /hello-elk/_doc/1111
{
  "Hello":"World1111!"
}
```

### 4. DELETE

Delete a document by ID
```
DELETE /hello-elk/_doc/1111
```


## Searching

### Find all documents with matching fields:
```
GET /hello-elk/_search
{
    "query": {
        "match" : {
            "hello" : "world"
        }
    }
}
```

### Find all documents with multiple matching fields, and wildcards:
```
GET /hello-elk/_search
{
    "query": {
        "bool" : {
            "must" : [
                {
                    "match_phrase" : {
                        "hello" : "world"
                    }
                },
                {
                    "wildcard": {
                        "world" : "*rld*"
                    }
                }
            ]
        }
    }
}
```

### Find all documents with not-matching fields:
```
GET /hello-elk/_search
{
    "query": {
        "bool" : {
            "must_not" : [
                {
                    "match_phrase" : {
                        "hello" : "world"
                    }
                }
            ]
        }
    }
}
```

### Put weights (booster) to query parts, highlight fields
```
GET /hello-elk/_search
{
    "query" : {
        "bool" : {
            "should" : [
                {   
                    "match_phrase" : {
                        "hello" : {
                            "query" : "world",
                            "boost" : 3
                        }
                    }
                },
                {   
                    "match_phrase" : {
                        "hello" : "Susi"
                    }
                }
            ]
        }
    }
}
```


### Fuzzy Searching
```
GET /hello-elk/_search
{
    "query": {
        "fuzzy": {
            "hello": {
                "value": "wrlt",
                "fuzziness": 2
            }
        }
    }
}
```

