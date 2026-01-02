# Script para ejecutar Sistema de Tienda (PowerShell)

Write-Host "Iniciando Sistema de Tienda..." -ForegroundColor Green
Write-Host ""

# Verificar si existe la carpeta bin
if (-not (Test-Path "bin")) {
    Write-Host "Error: Carpeta 'bin' no encontrada." -ForegroundColor Red
    Write-Host "Por favor, ejecuta primero: .\compile.ps1"
    Read-Host "Presiona Enter para continuar"
    exit
}

# Construir classpath con todas las librerías
$classpath = "bin"
$libFiles = Get-ChildItem -Path "lib" -Name "*.jar" -ErrorAction SilentlyContinue

if ($libFiles) {
    foreach ($libFile in $libFiles) {
        $classpath += ";lib\$libFile"
    }
    Write-Host "Classpath: $classpath" -ForegroundColor Cyan
} else {
    Write-Host "ADVERTENCIA: No se encontraron librerías en lib/" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "Ejecutando aplicación..." -ForegroundColor Green

# Ejecutar
java -cp $classpath com.tienda.main.Main

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "Error al ejecutar la aplicación" -ForegroundColor Red
    Read-Host "Presiona Enter para continuar"
}
