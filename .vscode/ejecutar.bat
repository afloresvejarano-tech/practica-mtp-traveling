@echo off
cd /d "%~dp0.."
if not exist bin mkdir bin
dir /s /b src\main\java\traveling\*.java > fuentes.txt
javac -encoding UTF-8 -d bin @fuentes.txt
if errorlevel 1 goto fin
java -cp bin traveling.%1
:fin
del fuentes.txt
