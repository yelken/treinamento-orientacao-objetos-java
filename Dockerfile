FROM openjdk:21-jdk-slim

WORKDIR /app

# Copia todo o código fonte para o container
COPY src /app/src

# Cria diretório para os binários compilados
RUN mkdir -p /app/bin

# Comando padrão (pode ser sobrescrito)
CMD ["java", "-version"]

