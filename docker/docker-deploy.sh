#!/bin/bash

# PREREQUISITES
info() {
    echo -e "\n$1\n"
}
error() {
    echo -e "\n** Ocorreu uma falha **\n"
    exit 1
}

# PARAMETERS
if [ "$1" == "" ]; then
    info "Sintaxe: comando <URI>\n
onde: URI é o endereço completo da imagem, no formato \"registry/image:tag\""
    exit 1
fi
URI=$1

# DERIVED VARS
# "##*<delimitador>" faz a substring a partir da ultima ocorrencia do delimitador
# "%%<delimitador>/" faz a substring ate andes da primeira ocorrencia do delimitador
TAG=${1##*/}
REGISTRY=${1%%/*}
IMAGE=${TAG%%:*}
VER=${TAG##*:}

# BUILD
# "2>" redireciona a saída de erro
# ":" faz o script seguir em caso de erro
info "1/4 -- Construindo imagem x86 $IMAGE versão $VER"
docker buildx create --name multiarch --driver docker-container --bootstrap 2> /dev/null || :
docker buildx use multiarch || error
docker buildx build --platform linux/amd64 --output type=docker -t $URI -f Dockerfile .. || error

# AUTH
info "2/4 -- Autenticando em $REGISTRY"
docker login $REGISTRY

# DEPLOY
info "3/4 -- Enviando imagem $URI"
docker push $URI || error

# FINISH
info "4/4 -- Deploy concluído"