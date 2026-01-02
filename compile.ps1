# Script para compilar Sistema de Tienda (PowerShell)

Write-Host "Compilando Sistema de Tienda..." -ForegroundColor Green
Write-Host ""

# Crear carpetas si no existen
if (-not (Test-Path "bin")) {
    New-Item -ItemType Directory -Path "bin" | Out-Null
    Write-Host "Carpeta 'bin' creada."
}

if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Path "lib" | Out-Null
    Write-Host "Carpeta 'lib' creada."
}

# Buscar sqlite-jdbc
$sqliteJar = Get-ChildItem -Path "lib" -Name "sqlite-jdbc*.jar" -ErrorAction SilentlyContinue | Select-Object -First 1

if ($sqliteJar) {
    Write-Host "Encontrado: lib\$sqliteJar"
    $classpath = "lib\$sqliteJar"
} else {
    Write-Host "ADVERTENCIA: sqlite-jdbc no encontrado en la carpeta lib/" -ForegroundColor Yellow
    Write-Host "Descargando desde GitHub..." -ForegroundColor Cyan
    
    try {
        [Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor [Net.SecurityProtocolType]::Tls12
        $url = "https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar"
        Invoke-WebRequest -Uri $url -OutFile "lib\sqlite-jdbc-3.44.0.0.jar" -UseBasicParsing
        Write-Host "SQLite JDBC descargado exitosamente" -ForegroundColor Green
        $classpath = "lib\sqlite-jdbc-3.44.0.0.jar"
    } catch {
        Write-Host "Error al descargar: $_" -ForegroundColor Red
        $classpath = ""
    }
}

Write-Host ""
Write-Host "Compilando archivos..." -ForegroundColor Cyan

# Compilar
$javaFiles = @(
    "src\com\tienda\main\*.java",
    "src\com\tienda\database\*.java",
    "src\com\tienda\models\*.java",
    "src\com\tienda\services\*.java",
    "src\com\tienda\ui\*.java"
)

if ($classpath) {
    javac -d bin -cp $classpath $javaFiles
} else {
    javac -d bin $javaFiles
}

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "¡Compilación exitosa!" -ForegroundColor Green
    Write-Host "Para ejecutar: ./run.ps1"
} else {
    Write-Host ""
    Write-Host "Error durante la compilación!" -ForegroundColor Red
}
