# Liberty Test Application - BadApp

## Build
1. `git clone` 
1. `mvn install`

## Run
Drop the `target/badapp.war` into Liberty's `dropins` folder

- Write a random message to messages.log: http://localhost:9080/badapp/Angry
- Write a random JSON message to SystemOut/SystemErr: http://localhost:9080/badapp/AngryJson
- Write 5 trace messages: http://localhost:9080/badapp/Chatty
- Write 20 trace messages: http://localhost:9080/badapp/Chatty?numTraces=20
- Leak 1k bytes: http://localhost:9080/badapp/Leaky
- Leak 1M bytes: http://localhost:9080/badapp/Leaky?numBytes=1000000
- Sleep for a random amount of time up to 5s: http://localhost:9080/badapp/Pokey
- Sleep for a random amount of time up to 60s: http://localhost:9080/badapp/Pokey?delay=60000
- Sleep for 125 +/- 25 ms: http://localhost:9080/badapp/Steady
- Request a system GC: http://localhost:9080/badapp/Impatient
- Start a thread every 10 seconds until we reach the 8th thread, then allow all threads to run together for 30 seconds: http://localhost:9080/badapp/Spinny
- Start a thread every 5 seconds until we reach the 16th thread, then allow all threads to run together for 8 seconds: http://localhost:9080/badapp/Spinny?threads=16&delay=5&finalDelay=8
- Start a thread every 3 seconds until we reach the 10th thread, then allow all threads to run together for 5 seconds: http://localhost:9080/badapp/Spinny?threads=10&delay=3&finalDelay=5
