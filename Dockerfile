FROM openjdk:21
MAINTAINER melaniia.com
COPY target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]