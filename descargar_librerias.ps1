# ==========================================
# Descargar librerías SQLite y SLF4J
# ==========================================

Write-Host "╔════════════════════════════════════════════════════════════════╗" -ForegroundColor Cyan
Write-Host "║     📦 Descargador de Dependencias - Sistema de Tienda      ║" -ForegroundColor Cyan
Write-Host "╚════════════════════════════════════════════════════════════════╝" -ForegroundColor Cyan
Write-Host ""

# Cambiar al directorio lib
$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
$libPath = Join-Path $projectPath "lib"

# Crear carpeta lib si no existe
if (-not (Test-Path $libPath)) {
    New-Item -Path $libPath -ItemType Directory -Force | Out-Null
    Write-Host "✅ Carpeta 'lib' creada" -ForegroundColor Green
}

Set-Location $libPath
Write-Host "📂 Directorio: $libPath" -ForegroundColor Yellow
Write-Host ""

# Configurar TLS 1.2 para descargas seguras
[Net.ServicePointManager]::SecurityProtocol = [Net.ServicePointManager]::SecurityProtocol -bor [Net.SecurityProtocolType]::Tls12

# Descargas requeridas
$downloads = @(
    @{
        Name = "SQLite JDBC"
        Url = "https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar"
        File = "sqlite-jdbc-3.44.0.0.jar"
    },
    @{
        Name = "SLF4J API"
        Url = "https://repo1.maven.org/maven2/org/slf4j/slf4j-api/1.7.36/slf4j-api-1.7.36.jar"
        File = "slf4j-api-1.7.36.jar"
    },
    @{
        Name = "SLF4J NOP"
        Url = "https://repo1.maven.org/maven2/org/slf4j/slf4j-nop/1.7.36/slf4j-nop-1.7.36.jar"
        File = "slf4j-nop-1.7.36.jar"
    }
)

Write-Host "🔄 Descargando dependencias..." -ForegroundColor Yellow
Write-Host ""

$failedDownloads = @()

foreach ($download in $downloads) {
    Write-Host "⬇️  Descargando: $($download.Name)..." -ForegroundColor Cyan
    
    try {
        if (Test-Path $download.File) {
            Write-Host "   ✅ Ya existe: $($download.File)" -ForegroundColor Green
        } else {
            Invoke-WebRequest -Uri $download.Url -OutFile $download.File -UseBasicParsing -ErrorAction Stop
            Write-Host "   ✅ Descargado: $($download.File)" -ForegroundColor Green
        }
    } catch {
        Write-Host "   ❌ Error descargando $($download.File)" -ForegroundColor Red
        Write-Host "   URL: $($download.Url)" -ForegroundColor Red
        $failedDownloads += $download.File
    }
}

Write-Host ""
Write-Host "════════════════════════════════════════════════════════════════" -ForegroundColor Gray

if ($failedDownloads.Count -eq 0) {
    Write-Host "✅ Todas las dependencias fueron descargadas correctamente" -ForegroundColor Green
    Write-Host ""
    Write-Host "Ahora puedes ejecutar la aplicación con:" -ForegroundColor Yellow
    Write-Host "   .\ejecutar.ps1" -ForegroundColor Cyan
} else {
    Write-Host "⚠️  Se encontraron problemas en las descargas:" -ForegroundColor Red
    foreach ($failed in $failedDownloads) {
        Write-Host "   - $failed" -ForegroundColor Red
    }
    Write-Host ""
    Write-Host "Por favor, intenta nuevamente o descarga manualmente las librerías." -ForegroundColor Yellow
}

Write-Host ""
