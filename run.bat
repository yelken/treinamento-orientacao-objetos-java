@echo off

if "%~1"=="" (
    echo Uso: run.bat [1-5^|rpg]
    echo Exemplo: run.bat 1  (Roda o Modulo 1)
    echo Exemplo: run.bat rpg (Roda o Projeto Final)
    goto :eof
)

set MODULE=%1
set CLASS_TO_RUN=

if "%MODULE%"=="1" set CLASS_TO_RUN=com.hub4it.oop.module1.MainModule1
if "%MODULE%"=="2" set CLASS_TO_RUN=com.hub4it.oop.module2.MainModule2
if "%MODULE%"=="3" set CLASS_TO_RUN=com.hub4it.oop.module3.MainModule3
if "%MODULE%"=="4" set CLASS_TO_RUN=com.hub4it.oop.module4.MainModule4
if "%MODULE%"=="5" set CLASS_TO_RUN=com.hub4it.oop.module5.MainModule5
if "%MODULE%"=="rpg" set CLASS_TO_RUN=com.hub4it.oop.finalproject.MainRPG

if "%CLASS_TO_RUN%"=="" (
    echo Modulo invalido. Use 1, 2, 3, 4, 5 ou rpg.
    goto :eof
)

echo Compilando e executando Modulo %MODULE%...

if not exist bin mkdir bin

REM Compila tudo recursivamente
dir /s /B src\*.java > sources.txt
javac -d bin @sources.txt
del sources.txt

REM Executa
java -cp bin %CLASS_TO_RUN%

