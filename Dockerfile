#primeira etapa com alias 'build'
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

#Estes comando server para que seja gerado um jar offline pelo maven
COPY mvnw .
COPY pom.xml .
COPY .mvn .mvn
RUN ./mvnw dependency:go-offline
COPY src src
RUN ./mvnw clean package -DskipTests

#Aqui começa a segunda etapa que é incializado pelo From. 
#Esta etapa resgatará o jar gerado pela etapa anterior por meio do alias dado ao primeira From como 'build'.
#Como o arquivo jar já foi feito na etapa anterior, basta copiá-lo para o novo contexto junto do jre para execução.
#Isso diminui o tamanho total do arquivo ao final
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

CMD ["java","-jar","app.jar"]