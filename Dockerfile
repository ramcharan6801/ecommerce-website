# Build stage: compile the servlets
FROM eclipse-temurin:17-jdk AS build

WORKDIR /app
COPY backend/src ./src
COPY backend/lib ./lib

RUN mkdir -p /app/classes && \
    javac -cp "lib/jakarta.servlet-api.jar:lib/mysql-connector-j-9.7.0.jar" \
    -d /app/classes src/dao/*.java src/model/*.java src/servlet/*.java

# Runtime stage: Tomcat serving the compiled app
FROM tomcat:10.1-jdk17

# Remove default Tomcat webapps (examples, docs, manager) to keep the image clean
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy web.xml and other WebContent files (JSPs, WEB-INF)
COPY backend/WebContent /usr/local/tomcat/webapps/backend

# Copy compiled classes from the build stage
COPY --from=build /app/classes /usr/local/tomcat/webapps/backend/WEB-INF/classes

# Copy the MySQL JDBC driver so Tomcat can load it
COPY backend/lib/mysql-connector-j-9.7.0.jar /usr/local/tomcat/lib/

EXPOSE 8080

CMD ["catalina.sh", "run"]
