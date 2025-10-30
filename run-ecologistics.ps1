# ==========================================
# ECOLOGISTICS S.A. - SCRIPT DE EJECUCIÓN PowerShell
# ==========================================

Write-Host ""
Write-Host "========================================"
Write-Host "  🚛 ECOLOGISTICS S.A. 🚛"
Write-Host "  Sistema de Integración de Envíos"
Write-Host "========================================"
Write-Host ""

# Verificar que estamos en el directorio correcto
if (-not (Test-Path "pom.xml")) {
    Write-Host "❌ Error: No se encontró pom.xml. Ejecute desde el directorio del proyecto." -ForegroundColor Red
    Read-Host "Presiona Enter para continuar"
    exit 1
}

# Mostrar información del proyecto
Write-Host "📋 Información del Proyecto:" -ForegroundColor Cyan
Write-Host "   - Nombre: EcoLogistics Integration Platform"
Write-Host "   - Versión: 1.0-SNAPSHOT"
Write-Host "   - Java: 17"
Write-Host "   - Apache Camel: 4.5.0"
Write-Host ""

# Función para mostrar progreso
function Show-Progress {
    param($Activity, $Status)
    Write-Host "🔄 $Activity" -ForegroundColor Yellow
    Write-Host "   $Status" -ForegroundColor Gray
}

# Paso 1: Limpiar y compilar
Show-Progress "Paso 1: Limpiando y compilando el proyecto..." "Ejecutando mvn clean compile..."

try {
    & "C:\Users\wande\scoop\apps\maven\current\bin\mvn.cmd" clean compile
    if ($LASTEXITCODE -ne 0) {
        throw "Error en la compilación"
    }
    Write-Host "✅ Compilación exitosa!" -ForegroundColor Green
} catch {
    Write-Host "❌ Error en la compilación: $_" -ForegroundColor Red
    Read-Host "Presiona Enter para continuar"
    exit 1
}

Write-Host ""

# Paso 2: Verificar archivos de entrada
Show-Progress "Paso 2: Verificando archivos de entrada..." "Verificando carpeta input y archivos CSV..."

if (-not (Test-Path "input")) {
    New-Item -ItemType Directory -Name "input" | Out-Null
    Write-Host "📁 Carpeta 'input' creada" -ForegroundColor Green
}

if (-not (Test-Path "input\envios.csv")) {
    if (Test-Path "envios.csv") {
        Copy-Item "envios.csv" "input\"
        Write-Host "📄 Archivo envios.csv copiado a input/" -ForegroundColor Green
    }
}

Write-Host ""
Write-Host "📁 Archivos en carpeta input:" -ForegroundColor Cyan
Get-ChildItem "input\*.csv" | Format-Table Name, Length, LastWriteTime

Write-Host ""
Write-Host "🚀 Paso 3: Iniciando aplicación EcoLogistics..." -ForegroundColor Green
Write-Host ""
Write-Host "💡 La aplicación se ejecutará en:" -ForegroundColor Cyan
Write-Host "   - Puerto: 9876"
Write-Host "   - Endpoints disponibles:"
Write-Host "     • GET  http://localhost:9876/envios"
Write-Host "     • GET  http://localhost:9876/envios/{id}"
Write-Host "     • POST http://localhost:9876/envios"
Write-Host ""
Write-Host "⚠️  Presiona Ctrl+C para detener la aplicación" -ForegroundColor Yellow
Write-Host ""

Read-Host "Presiona Enter para iniciar la aplicación"

# Paso 3: Ejecutar aplicación
try {
    & "C:\Users\wande\scoop\apps\maven\current\bin\mvn.cmd" exec:java
} catch {
    Write-Host "❌ Error al ejecutar la aplicación: $_" -ForegroundColor Red
} finally {
    Write-Host ""
    Write-Host "🛑 Aplicación detenida." -ForegroundColor Yellow
    Write-Host ""
    Read-Host "Presiona Enter para continuar"
}