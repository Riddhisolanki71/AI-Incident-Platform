FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

RUN mkdir -p /root/.m2

RUN printf '%s\n' \
'<settings xmlns="http://maven.apache.org/SETTINGS/1.2.0">' \
'  <mirrors>' \
'    <mirror>' \
'      <id>aliyun-central</id>' \
'      <mirrorOf>central</mirrorOf>' \
'      <url>https://maven.aliyun.com/repository/central</url>' \
'    </mirror>' \
'  </mirrors>' \
'</settings>' \
> /root/.m2/settings.xml

COPY pom.xml .
COPY src ./src

RUN mvn -B -U clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 10000

ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar app.jar"]