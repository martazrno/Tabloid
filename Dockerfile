FROM eclipse-temurin:17-jdk

#copy application JAR into container
COPY target/*.jar app.jar

EXPOSE 8080

# start app
ENTRYPOINT ["java","-jar","app.jar"]