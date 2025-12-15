# Elasticsearch & Kibana Demo

Demonstrates the following component: 
* __ElasticSearchIndexService__

## Prerequisites
- [Docker](https://docs.docker.com/get-docker/)

__ATTENTION__: Check the [application.properties](src/main/resources/application.properties) file to fix if some settings (e.g. path) are different on your host!
## Run

Start the __rabbitmq container__:
```shell
docker-compose up
```

## Services

### Elasticsearch + KIBANA

- [KIBANA Dashboard](http://localhost:5601/)

**ATTENTION**: At the first time login - you have to finish the setup

- Connect to elasticsearch-server: ```http://elastic_search:9200```
- Open in interactive shell into the kibana container: ```docker exec -it paperlessservices-kibanba-1 bash```
- Run ```kibana-verification-code``` and remember the verification-code
- Continue at the KIBANA Frontend, and enter the verification code there
- Kibana does some setup processing, and will finally open the dashboard
- From the Management-category run the "Dev Tools" to get to know the Kibana/Elastiscearch API

For a first walk-through use the source-snippets of [Getting Started with Dev Tools in Elasticsearch](https://maelfabien.github.io/bigdata/DevTools/#)


### ElasticSearchIndexService

Use ElasticSearch to index documents (for later searching)

see [elastic.co: Getting started Java](https://www.elastic.co/guide/en/elasticsearch/client/java-api-client/current/getting-started-java.html)

To use the repository-pattern also with elasticsearch, see also [Introduction to Spring Data Elasticsearch](https://www.baeldung.com/spring-data-elasticsearch-tutorial)