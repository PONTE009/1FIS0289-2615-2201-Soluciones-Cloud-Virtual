FROM amazoncorretto:21-alpine
#FROM --platform=linux/amd64 amazoncorretto:21-alpine
LABEL authors="williamssandroponteramirez"
LABEL version="1.0"
LABEL descripcion = "Servicio que se subirá a la nube de AWS (ECR, ECS)"
VOLUME /tmp
EXPOSE 80
#COPY build/libs/*.jar cloud.jar
COPY build/libs/api.service.cloud.demo-0.0.1-SNAPSHOT.jar cloud.jar
ENTRYPOINT ["java", "-jar", "cloud.jar"]