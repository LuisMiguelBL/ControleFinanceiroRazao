# --- Estágio 1: build ---
# Usa uma imagem com Maven + JDK só para compilar o projeto
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copia primeiro só o pom.xml para aproveitar cache de dependências
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Agora copia o código-fonte e empacota o .jar
COPY src ./src
RUN mvn clean package -DskipTests

# --- Estágio 2: runtime ---
# Imagem final, bem mais leve, só com o Java (sem o Maven)
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copia o .jar gerado no estágio anterior
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
 