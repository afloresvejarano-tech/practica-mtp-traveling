@echo off
REM Compila todo el proyecto y ejecuta la clase indicada (Main o Pruebas).
REM Lo usa el boton de Code Runner. Uso: ejecutar.bat Main
cd /d "%~dp0.."
if not exist bin mkdir bin
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d bin @fuentes.txt
if errorlevel 1 goto fin
java -cp bin traveling.%1
:fin
del fuentes.txt
