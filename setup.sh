#!/bin/bash
# Run this INSIDE the folder that holds all the files:  bash setup.sh
# It builds the real Maven folder structure in ../employee-management
set -e
SRC="$(pwd)"
R="../employee-management"
J="$R/src/main/java/com/example/ems"
T="$R/src/main/resources"
mkdir -p $J/controller $J/service $J/repository $J/model $J/config $J/security $J/exception
mkdir -p $T/templates $T/static/css $T/static/js $R/sql

cp pom.xml README.md .gitignore .env $R/
cp schema.sql $R/sql/
cp application.properties $T/
cp *.html $T/templates/
cp style.css $T/static/css/
cp app.js $T/static/js/
cp EmployeeManagementApplication.java $J/
cp AuthController.java EmployeeController.java $J/controller/
cp EmployeeService.java $J/service/
cp UserRepository.java EmployeeRepository.java $J/repository/
cp User.java Employee.java $J/model/
cp SecurityConfig.java DataInitializer.java $J/config/
cp CustomUserDetailsService.java $J/security/
cp DuplicateEmployeeException.java GlobalExceptionHandler.java $J/exception/
echo "Done. Project created at: $(cd $R && pwd)"
