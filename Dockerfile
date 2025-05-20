FROM tomcat:9.0-jdk21
COPY target/topjava.war /usr/local/tomcat/webapps/topjava.war
COPY config /opt/topjava/config
EXPOSE 8080