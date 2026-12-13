FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY src ./src
COPY data ./data
COPY frontend ./frontend

RUN javac --add-modules jdk.httpserver -d out src/Main.java

CMD ["sh", "-c", "java --add-modules jdk.httpserver -cp out Main"]
