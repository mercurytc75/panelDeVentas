@echo off
REM Script para ejecutar el Sistema de Tienda

echo Iniciando Sistema de Tienda...
echo.

REM Verificar si existe la carpeta bin
if not exist "bin" (
    echo Error: Carpeta 'bin' no encontrada.
    echo Por favor, ejecuta primero: compile.bat
    pause
    exit /b 1
)

REM Buscar sqlite-jdbc en lib
setlocal enabledelayedexpansion
set SQLITE_JAR=
for %%f in (lib\sqlite-jdbc*.jar) do (
    set SQLITE_JAR=%%f
)

if "!SQLITE_JAR!"=="" (
    echo.
    echo ADVERTENCIA: sqlite-jdbc no encontrado en la carpeta lib/
    echo La aplicacion podria no funcionar correctamente.
    echo Por favor, descarga sqlite-jdbc desde:
    echo https://github.com/xerial/sqlite-jdbc/releases
    echo.
    set CLASSPATH=bin
) else (
    set CLASSPATH=bin;lib\!SQLITE_JAR!
)

REM Ejecutar
echo Classpath: !CLASSPATH!
java -cp !CLASSPATH! com.tienda.ui.VentanaPrincipal

if %errorlevel% neq 0 (
    echo.
    echo Error al ejecutar la aplicacion.
    pause
)
