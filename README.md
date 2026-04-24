The API design is like this:
* will mean /api/v1

To access all the rooms the uri would be */rooms  <--- This is also the POST location for adding new rooms.
To access specific rooms the uri would be */rooms/{roomid}  <--- This is also the DELETE method for removing rooms
To access all the sensors the uri would be */sensors  <--- This is also the POST location for adding new rooms.
To access specific sensors the uri would be */sensors/{sensorid}  <--- This is also the DELETE method for removing rooms
To access the sensors reading the uri is */sensors/{sensorid}/read


The way this server was built and ran was via netbeans 29 with tomcat 9 installed

Some demo CURL commands:
http://localhost:8080/Cousework2/api/v1/rooms/
http://localhost:8080/Cousework2/api/v1/sensors
http://localhost:8080/Cousework2/api/v1/sensors?type=C02
http://localhost:8080/Cousework2/api/v1/rooms/LIB-100
http://localhost:8080/Cousework2/api/v1/sensors/Smo-008




The Starting uri Will be at /api/v1/Landingpage
