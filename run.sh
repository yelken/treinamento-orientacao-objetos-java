#!/bin/bash

# Verificar se um módulo foi passado
if [ -z "$1" ]; then
    echo "Uso: ./run.sh [1-5|rpg]"
    echo "Exemplo: ./run.sh 1  (Roda o Módulo 1)"
    echo "Exemplo: ./run.sh rpg (Roda o Projeto Final)"
    exit 1
fi

MODULE=$1
CLASS_TO_RUN=""

case $MODULE in
  1)
    CLASS_TO_RUN="com.hub4it.oop.module1.MainModule1"
    ;;
  2)
    CLASS_TO_RUN="com.hub4it.oop.module2.MainModule2"
    ;;
  3)
    CLASS_TO_RUN="com.hub4it.oop.module3.MainModule3"
    ;;
  4)
    CLASS_TO_RUN="com.hub4it.oop.module4.MainModule4"
    ;;
  5)
    CLASS_TO_RUN="com.hub4it.oop.module5.MainModule5"
    ;;
  rpg)
    CLASS_TO_RUN="com.hub4it.oop.finalproject.MainRPG"
    ;;
  *)
    echo "Módulo inválido. Use 1, 2, 3, 4, 5 ou rpg."
    exit 1
    ;;
esac

echo "Compilando e executando Módulo $MODULE..."

# Compila todos os arquivos java dentro de src
# Encontra todos os .java, e compila jogando os .class em bin/
find src -name "*.java" > sources.txt
javac -d bin @sources.txt
rm sources.txt

# Executa a classe principal escolhida
java -cp bin $CLASS_TO_RUN

