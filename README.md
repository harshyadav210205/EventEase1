EventEase - Event Management & Ticket Booking (Spring Boot + JPA + MySQL)

How to run:
1. Make sure you have Java 23 (Amazon Corretto 23) installed and configured in IntelliJ.
2. Make sure MySQL is installed and running.
3. Create the database:
   - Open MySQL and run: CREATE DATABASE eventdb;
4. Import the project in IntelliJ:
   - File -> Open -> select the folder 'EventEase'
5. Build and run:
   - Run 'EventEaseApplication' main class or use: mvn spring-boot:run
6. Test endpoints with Postman:
   - Create user: POST http://localhost:8080/api/users/register
     { "name":"Himanshu", "email":"himanshu@gmail.com", "password":"1234" }
   - Add event: POST http://localhost:8080/api/events/add
     { "title":"Tech Fest", "location":"Bhopal", "date":"2025-12-10", "price":500, "availableSeats":100 }
   - Book tickets: POST http://localhost:8080/api/bookings/book/1/1?count=2

Database credentials are pre-filled in src/main/resources/application.properties:
username: root
password: Himanshu@2004

Change them if needed.

