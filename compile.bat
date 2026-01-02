@echo off
REM Script para compilar el Sistema de Tienda

echo Compilando Sistema de Tienda...
echo.

REM Crear carpeta bin si no existe
if not exist "bin" (
    mkdir bin
    echo Carpeta 'bin' creada.
)

REM Crear carpeta lib si no existe
if not exist "lib" (
    mkdir lib
    echo Carpeta 'lib' creada.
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
    echo Por favor, descarga sqlite-jdbc desde:
    echo https://github.com/xerial/sqlite-jdbc/releases
    echo.
    echo Continuando solo con compilación local...
    set CLASSPATH=
) else (
    echo Encontrado: !SQLITE_JAR!
    set CLASSPATH=lib\!SQLITE_JAR!
)

REM Compilar
echo.
echo Compilando archivos...
javac -d bin -cp !CLASSPATH! src\com\tienda\main\*.java src\com\tienda\database\*.java src\com\tienda\models\*.java src\com\tienda\services\*.java src\com\tienda\ui\*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilacion exitosa!
    echo Para ejecutar la aplicacion, ejecuta: run.bat
) else (
    echo.
    echo Error durante la compilacion!
)

pause
