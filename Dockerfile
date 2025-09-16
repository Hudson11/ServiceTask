# ---------------------------
# STAGE 1: Build da aplicação
# ---------------------------
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Define diretório de trabalho
WORKDIR /app

# Copia o pom.xml e baixa dependências em cache
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copia o código-fonte
COPY src ./src

# Compila o projeto e gera o jar
RUN mvn clean package -DskipTests

# ---------------------------
# STAGE 2: Runtime
# ---------------------------
FROM eclipse-temurin:21-jre-alpine

# Define diretório de trabalho
WORKDIR /app

# Copia o jar da fase de build
COPY --from=builder /app/target/*.jar app.jar

# Expondo a porta padrão do Spring Boot
EXPOSE 8081

# Configuração para rodar com Java 21
ENTRYPOINT ["java", "-jar", "app.jar"]