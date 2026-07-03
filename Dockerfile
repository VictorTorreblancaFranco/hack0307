# Dockerfile solicitado para evaluacion: multistage y etapa final scratch.
# Construye una imagen nativa pequena usando Spring AOT + GraalVM.
FROM ghcr.io/graalvm/native-image-community:21-muslib AS build

WORKDIR /workspace

COPY pom.xml .
COPY src ./src

RUN microdnf install -y maven findutils tar gzip && \
    mvn -Pnative -DskipTests native:compile

FROM scratch

ARG APP_UID=10001
USER ${APP_UID}:${APP_UID}

ENV SERVER_PORT=8090
EXPOSE 8090

COPY --from=build /workspace/target/hackathon-student-service /app

ENTRYPOINT ["/app"]
