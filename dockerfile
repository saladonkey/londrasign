FROM hub.agcs.agetic.gob.bo/dockerhub-proxy/library/maven:3.8.6-openjdk-11 as build
WORKDIR /app
COPY . .
RUN mvn clean
RUN mvn package


# FROM openjdk:11
FROM build as development-londra
WORKDIR /app
COPY --from=build /app/target/services-0.0.1-SNAPSHOT.jar /opt/services.jar
# ENTRYPOINT ["/usr/local/openjdk-11/bin/java", "-jar", "/opt/services.jar"]
CMD ["java", "-jar", "/opt/services.jar"]

FROM build as testing-londra
WORKDIR /app
COPY --from=build /app/target/services-0.0.1-SNAPSHOT.jar /opt/services.jar
# ENTRYPOINT ["/usr/local/openjdk-11/bin/java", "-jar", "/opt/services.jar"]
CMD ["java", "-jar", "/opt/services.jar"]
