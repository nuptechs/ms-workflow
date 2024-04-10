#!/bin/bash

# PREREQUISITES
error() {
    echo -e "\n** Ocorreu uma falha **\n"
    exit 1
}

# CLEAN
echo -e "\nRemovendo o cloudsupport-archetype-backend\n"
sleep 1
docker rm cloudsupport-archetype-backend --force 2> /dev/null || error

# FINISH
echo -e "\nConcluído\n"