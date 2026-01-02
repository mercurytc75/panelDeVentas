@echo off
REM Script para descargar SQLite JDBC

echo Descargando SQLite JDBC...
echo.

REM Crear carpeta lib si no existe
if not exist "lib" (
    mkdir lib
    echo Carpeta 'lib' creada.
)

REM Descargar usando PowerShell
powershell -NoProfile -ExecutionPolicy Bypass -Command ^
  "try { ^
    [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor [Net.SecurityProtocolType]::Tls12; ^
    Invoke-WebRequest -Uri 'https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar' -OutFile 'lib\sqlite-jdbc-3.44.0.0.jar' -UseBasicParsing; ^
    Write-Host 'Descarga completada exitosamente!'; ^
  } catch { ^
    Write-Host 'Error durante la descarga:' $_; ^
  }"

echo.
echo Si la descarga fue exitosa, ahora puedes ejecutar: compile.bat

pause
