# Liberty Test Application - BadApp

## Build
1. `git clone` 
1. `mvn install`

## Run
Drop the `target/badapp.war` into Liberty's `dropins` folder

- Write a random message to messages.log: http://localhost:9080/badapp/Angry
- Write 5 trace messages: http://localhost:9080/badapp/Chatty
- Write 20 trace messages: http://localhost:9080/badapp/Chatty?numTraces=20

