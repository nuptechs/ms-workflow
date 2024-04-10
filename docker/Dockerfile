# ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
# BUILD STAGE
# ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

# Base Linux: Debian buster slim
# Image size: ~230MB
# Memory usage: > 400MB
# Java: Optimized JRE 17
FROM eclipse-temurin:17 as build-stage

# Create a custom Java runtime
# See https://blog.adoptium.net/2021/10/jlink-to-produce-own-runtime
# Full legacy JRE: --add-modules java.base,java.compiler,java.datatransfer,java.desktop,java.instrument,java.logging,java.management,java.management.rmi,java.naming,java.net.http,java.prefs,java.rmi,java.scripting,java.se,java.security.jgss,java.security.sasl,java.smartcardio,java.sql,java.sql.rowset,java.transaction.xa,java.xml,java.xml.crypto,jdk.accessibility,jdk.charsets,jdk.crypto.cryptoki,jdk.crypto.ec,jdk.dynalink,jdk.httpserver,jdk.incubator.foreign,jdk.incubator.vector,jdk.internal.vm.ci,jdk.internal.vm.compiler,jdk.internal.vm.compiler.management,jdk.jdwp.agent,jdk.jfr,jdk.jsobject,jdk.localedata,jdk.management,jdk.management.agent,jdk.management.jfr,jdk.naming.dns,jdk.naming.rmi,jdk.net,jdk.nio.mapmode,jdk.sctp,jdk.security.auth,jdk.security.jgss,jdk.unsupported,jdk.xml.dom,jdk.zipfs \
# Run for inspecting module dependencies:
#   >jdeps -s -R --class-path 'BOOT-INF/lib/*' --multi-release 17 target/cloudsupport-apigw-0001.jar
RUN $JAVA_HOME/bin/jlink \
         --add-modules java.base,java.compiler,java.datatransfer,java.desktop,java.instrument,java.logging,java.management,java.management.rmi,java.naming,java.net.http,java.prefs,java.rmi,java.scripting,java.se,java.security.jgss,java.security.sasl,java.smartcardio,java.sql,java.sql.rowset,java.transaction.xa,java.xml,java.xml.crypto,jdk.accessibility,jdk.charsets,jdk.crypto.cryptoki,jdk.crypto.ec,jdk.dynalink,jdk.httpserver,jdk.incubator.foreign,jdk.incubator.vector,jdk.internal.vm.ci,jdk.internal.vm.compiler,jdk.internal.vm.compiler.management,jdk.jdwp.agent,jdk.jfr,jdk.jsobject,jdk.localedata,jdk.management,jdk.management.agent,jdk.management.jfr,jdk.naming.dns,jdk.naming.rmi,jdk.net,jdk.nio.mapmode,jdk.sctp,jdk.security.auth,jdk.security.jgss,jdk.unsupported,jdk.xml.dom,jdk.zipfs \
         --strip-debug \
         --no-man-pages \
         --no-header-files \
         --compress=2 \
         --output /javaruntime

# Deps
WORKDIR /app
COPY pom.xml .
COPY .mvn ./.mvn
COPY mvn* .
RUN chmod +x mvnw
RUN ./mvnw dependency:resolve

# Copy the app
COPY src ./src

# Build
RUN ./mvnw -DskipTests package

# ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
# RUNTIME
# ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

FROM debian:buster-slim as production-stage
WORKDIR /app
ENV JAVA_HOME=/opt/java/openjdk
ENV PATH "${JAVA_HOME}/bin:${PATH}"
ENV JAVA_OPTS=""
COPY --from=build-stage /javaruntime $JAVA_HOME
COPY --from=build-stage /app/target/*.jar ./app.jar
VOLUME /tmp
# Java 8 or later running on Linux will use file:/dev/urandom by default
# -Djava.security.egd=file:/dev/./urandom
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -jar /app/app.jar" ]
