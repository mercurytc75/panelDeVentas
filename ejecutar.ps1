# ==========================================
# Script para ejecutar la Aplicación de Tienda
# ==========================================

Write-Host "╔════════════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║     🏪 SISTEMA DE TIENDA PROFESIONAL - Ejecución           ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

# Cambiar al directorio del proyecto
$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

Write-Host "📂 Directorio de proyecto: $projectPath" -ForegroundColor Yellow

# Verificar que las librerías existan
$libFiles = @(
    "lib\sqlite-jdbc-3.44.0.0.jar",
    "lib\slf4j-api-1.7.36.jar",
    "lib\slf4j-nop-1.7.36.jar"
)

Write-Host ""
Write-Host "🔍 Verificando librerías requeridas..." -ForegroundColor Yellow

$allFound = $true
foreach ($lib in $libFiles) {
    if (Test-Path $lib) {
        Write-Host "   ✅ $lib" -ForegroundColor Green
    } else {
        Write-Host "   ❌ $lib - NO ENCONTRADO" -ForegroundColor Red
        $allFound = $false
    }
}

if (-not $allFound) {
    Write-Host ""
    Write-Host "⚠️  Algunas librerías no fueron encontradas." -ForegroundColor Red
    Write-Host "   Ejecuta primero: .\descargar_librerias.ps1" -ForegroundColor Yellow
    exit 1
}

# Compilar si es necesario
Write-Host ""
Write-Host "🔨 Compilando código (si es necesario)..." -ForegroundColor Yellow

$binPath = Join-Path $projectPath "bin"
if (-not (Test-Path $binPath)) {
    New-Item -Path $binPath -ItemType Directory -Force | Out-Null
}

$classpath = "lib\sqlite-jdbc-3.44.0.0.jar;lib\slf4j-api-1.7.36.jar;lib\slf4j-nop-1.7.36.jar"

try {
    # Compilar todas las clases
    javac -d bin -cp $classpath `
        src\com\tienda\database\*.java `
        src\com\tienda\models\*.java `
        src\com\tienda\services\*.java `
        src\com\tienda\ui\*.java `
        src\com\tienda\main\*.java 2>&1 | Where-Object { $_ -notmatch "^$" }
    
    Write-Host "✅ Compilación completada" -ForegroundColor Green
} catch {
    Write-Host "❌ Error en compilación: $_" -ForegroundColor Red
    exit 1
}

# Ejecutar la aplicación
Write-Host ""
Write-Host "🚀 Iniciando la aplicación..." -ForegroundColor Green
Write-Host ""

java -cp "bin;$classpath" com.tienda.ui.VentanaPrincipal 2>&1 | Where-Object { 
    $_ -notmatch "WARNING" -and 
    $_ -notmatch "USE" -and 
    $_ -notmatch "Restricted" -and
    $_ -notmatch "^$"
}

Write-Host ""
Write-Host "👋 Aplicación cerrada" -ForegroundColor Yellow
