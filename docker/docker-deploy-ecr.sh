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
if [ "$1" == "" ] || [ "$2" == "" ] || [ "$3" == "" ] || [ "$4" == "" ]; then
    info "Sintaxe: comando <URI> <ACCESS_KEY> <SECRET_KEY> <PROFILE>\n
onde: URI é o endereço completo da imagem, no formato \"registry/image:tag\"
      ACCESS_KEY e SECRET_KEY são as credenciais IAM
      PROFILE é o nome do profile local que será criado para armazenar as credenciais IAM"
    exit 1
fi
URI=$1
ACCESS_KEY="$2"
SECRET_KEY="$3"
PROFILE=$4

# DERIVED VARS
# "##*<delimitador>" faz a substring a partir da ultima ocorrencia do delimitador
# "%%<delimitador>/" faz a substring ate andes da primeira ocorrencia do delimitador
# ${variable//regexp/string} substitui todas as ocorrências a regexp por string
TAG=${1##*/}
REGISTRY=${1%%/*}
IMAGE=${TAG%%:*}
VER=${TAG##*:}
TEMP=${REGISTRY//\.amazonaws\.com/}
REGION=${TEMP##*.}

# BUILD
# "2>" redireciona a saída de erro
# ":" faz o script seguir em caso de erro
info "1/4 -- Construindo imagem x86 $IMAGE versão $VER"
docker buildx create --name multiarch --driver docker-container --bootstrap 2> /dev/null || :
docker buildx use multiarch || error
docker buildx build --platform linux/amd64 --output type=docker -t $URI -f Dockerfile .. || error

# AUTH
info "2/4 -- Autenticando em $REGISTRY região $REGION"
aws configure set profile.$PROFILE.aws_access_key_id $ACCESS_KEY || error
aws configure set profile.$PROFILE.aws_secret_access_key $SECRET_KEY || error
aws ecr get-login-password --region $REGION --profile $PROFILE | docker login --username AWS --password-stdin $REGISTRY || error

# DEPLOY
info "3/4 -- Enviando imagem $URI"
docker push $URI || error

# FINISH
info "4/4 -- Deploy concluído"