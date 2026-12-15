# Employee Management System (2-Tier: Spring Boot + MySQL)

## Prerequisites
JDK 17+, Maven 3.9+ (or use an IDE), MySQL 8+.
Check: `java -version`, `mvn -version`, `mysql --version`

## 1. Create the database
    mysql -u root -p < sql/schema.sql

## 2. Configure
Edit `src/main/resources/application.properties` -> set `spring.datasource.username` and `spring.datasource.password`.

## 3. Run
    mvn spring-boot:run
Open http://localhost:8080 and log in with `admin` / `Admin@123`
(the admin user is created automatically with a BCrypt hash on first start).

## 4. Test checklist
- Open /dashboard while logged out -> redirected to /login.
- Wrong password -> "Invalid username or password."
- Add employee; try same ID or same email again -> duplicate error on that field.
- Leave fields empty / phone "abc" -> validation errors.
- Search by ID or name; edit; delete (confirm dialog appears).
- Logout -> back on login page; Back button cannot show the dashboard without login.

## Troubleshooting
- `Access denied for user 'root'` -> wrong MySQL password in application.properties.
- `Communications link failure` / `Connection refused` -> MySQL not running or wrong port.
- `Unknown database 'employee_management'` -> run sql/schema.sql first.
- `Port 8080 already in use` -> set `server.port=8081`.
- `release version 17 not supported` -> install JDK 17+ and set JAVA_HOME.
- Cannot log in after changing the admin row manually -> delete the row from `users`; it is re-created on restart.

## AWS deployment (after local testing)
1. RDS: create a MySQL 8 instance (Free tier, Public access = No). Security group `rds-sg`: allow TCP 3306 only from `ec2-sg`.
2. Run schema.sql against RDS (from the EC2 box: `mysql -h <rds-endpoint> -u admin -p < schema.sql`).
3. EC2: Amazon Linux 2023, t3.micro. Security group `ec2-sg`: SSH 22 from your IP only; 8080 (or 80/443 behind a proxy) from the internet.
4. IAM: create an EC2 instance role (e.g. read access to Secrets Manager/SSM for the DB password); never put AWS keys in code.
5. Build: `mvn clean package` -> `target/employee-management-1.0.0.jar`; copy with `scp`.
6. On EC2: `sudo dnf install -y java-17-amazon-corretto`, then run with env vars:
   `SPRING_DATASOURCE_URL=jdbc:mysql://<rds-endpoint>:3306/employee_management SPRING_DATASOURCE_USERNAME=admin SPRING_DATASOURCE_PASSWORD=*** java -jar employee-management-1.0.0.jar`
7. Make it a systemd service so it restarts on reboot. Change the default admin password and use HTTPS before real use.
