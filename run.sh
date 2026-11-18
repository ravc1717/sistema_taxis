#!/bin/bash
set -e

echo "🧹 Limpiando compilaciones previas..."
mvn clean package -DskipTests

echo "🛠️ Reiniciando contenedores..."
docker-compose down

echo "🚀 Levantando MySQL y Spring Boot..."
docker-compose up -d --build

echo "✅ Sistema listo en http://localhost:9090"
echo "📜 Mostrando logs de Spring Boot y MySQL..."

# Mostrar logs de ambos contenedores en paralelo y guardarlos en archivos
docker logs -f sistema_taxis_app | tee spring.log &
docker logs -f mysql_pnc | tee mysql.log &
wait
