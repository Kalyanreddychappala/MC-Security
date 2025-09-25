FROM openjdk:17

WORKDIR /app/registration/

COPY target/user-registration*.jar /app/registration/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar  --spring.profiles.active=docker" ]