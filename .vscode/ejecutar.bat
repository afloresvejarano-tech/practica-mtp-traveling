@echo off
REM Compila el nucleo de la fase de patrones y ejecuta la clase indicada (Main o Pruebas).
REM Lo usa el boton de Code Runner. Uso: ejecutar.bat Main
REM La interfaz grafica (paquete mtp) se ejecuta con Maven: mvn clean javafx:run
cd /d "%~dp0.."
if not exist bin mkdir bin
dir /s /b src\main\java\traveling\*.java > fuentes.txt
javac -encoding UTF-8 -d bin @fuentes.txt
if errorlevel 1 goto fin
java -cp bin traveling.%1
:fin
del fuentes.txt
