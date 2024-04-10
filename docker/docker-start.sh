#!/bin/bash

# PREREQUISITES
error() {
    echo -e "\n** Ocorreu uma falha **\n"
    exit 1
}

# CLEAN
echo -e "\nRemovendo container cloudsupport-archetype-backend\n"
sleep 1
docker rm cloudsupport-archetype-backend --force 2> /dev/null || error

# BUILD
echo -e "\nCriando imagem do cloudsupport-archetype-backend\n"
sleep 1
## ".." means the Docker build context is the parent folder
docker build -t cloudsupport-archetype-backend -f Dockerfile .. || error

# RUN
echo -e "\nExecutando o cloudsupport-archetype-backend\n"
sleep 1
docker run -d --name cloudsupport-archetype-backend -p 8282:8282 cloudsupport-archetype-backend || error

# FINISH
echo -e "\nAcesse: http://localhost:8282:8282\n"