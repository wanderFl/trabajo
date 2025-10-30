@echo off
REM ==========================================
REM  ECOLOGISTICS S.A. - SCRIPT DE EJECUCIÓN
REM ==========================================
echo.
echo ========================================
echo   🚛 ECOLOGISTICS S.A. 🚛
echo   Sistema de Integración de Envíos
echo ========================================
echo.

REM Verificar que estamos en el directorio correcto
if not exist "pom.xml" (
    echo ❌ Error: No se encontró pom.xml. Ejecute desde el directorio del proyecto.
    pause
    exit /b 1
)

REM Mostrar información del proyecto
echo 📋 Información del Proyecto:
echo    - Nombre: EcoLogistics Integration Platform
echo    - Versión: 1.0-SNAPSHOT
echo    - Java: 17
echo    - Apache Camel: 4.5.0
echo.

REM Paso 1: Limpiar y compilar
echo 🔧 Paso 1: Limpiando y compilando el proyecto...
C:\Users\wande\scoop\apps\maven\current\bin\mvn.cmd clean compile
if errorlevel 1 (
    echo ❌ Error en la compilación
    pause
    exit /b 1
)

echo.
echo ✅ Compilación exitosa!
echo.

REM Paso 2: Verificar archivos de entrada
echo 📁 Paso 2: Verificando archivos de entrada...
if not exist "input" mkdir input
if not exist "input\envios.csv" (
    echo 📄 Copiando archivo de ejemplo envios.csv...
    copy envios.csv input\
)

echo.
echo 📁 Archivos en carpeta input:
dir input\*.csv

echo.
echo 🚀 Paso 3: Iniciando aplicación EcoLogistics...
echo.
echo 💡 La aplicación se ejecutará en:
echo    - Puerto: 9876
echo    - Endpoints disponibles:
echo      • GET  http://localhost:9876/envios
echo      • GET  http://localhost:9876/envios/{id}
echo      • POST http://localhost:9876/envios
echo.
echo ⚠️  Presiona Ctrl+C para detener la aplicación
echo.
pause

REM Paso 3: Ejecutar aplicación
C:\Users\wande\scoop\apps\maven\current\bin\mvn.cmd exec:java

echo.
echo 🛑 Aplicación detenida.
echo.
pause