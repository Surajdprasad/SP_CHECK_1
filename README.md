Simple Spring Boot + Thymeleaf application


How to run:
1. Install Java 17 and Maven.
2. Create a MySQL database named `demo_db` and update username/password in src/main/resources/application.properties
3. From project root run: mvn spring-boot:run
4. Open http://localhost:8080

Notes:
- Admin panel: http://localhost:8080/admin/profiles
- Create profiles and then go to home to select profile for landing page.
- This is a minimal, clean starter. Add authentication, validations and file uploads as needed.
