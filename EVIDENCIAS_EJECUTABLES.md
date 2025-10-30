# EVIDENCIAS EJECUTABLES - Proyecto EcoLogistics

## 📋 Comandos para Validación Completa

### 1. Verificar Estructura del Proyecto
```bash
ls -la
# Resultado esperado: envios.csv, pom.xml, src/, openapi.yaml, postman_collection.json
```

### 2. Compilación Exitosa
```bash
mvn clean compile
# Resultado esperado: BUILD SUCCESS
```

### 3. Ejecución de la Aplicación
```bash
mvn exec:java
# Logs esperados:
# 🚛 ECOLOGISTICS S.A. - SISTEMA DE INTEGRACIÓN 🚛
# Starting Undertow server on http://localhost:9876
# Routes startup (total:4 rest-dsl:3)
```

### 4. Validación de Endpoints (ejecutar en otra terminal)
```bash
# GET todos los envíos
curl http://localhost:9876/envios
# Respuesta esperada: Array JSON con 5 envíos del CSV

# GET envío específico
curl http://localhost:9876/envios/001
# Respuesta esperada: JSON del envío 001

# POST nuevo envío
curl -X POST http://localhost:9876/envios \
  -H "Content-Type: application/json" \
  -d '{"idEnvio":"TEST","cliente":"Prueba","direccion":"Test St","estado":"Pendiente"}'
# Respuesta esperada: 201 Created
```

### 5. Validación OpenAPI
```bash
# Ver especificación OpenAPI
curl http://localhost:9876/api-docs
# Resultado: Documentación OpenAPI válida
```

### 6. Archivo CSV Original
```bash
type envios.csv
# Contenido:
# id_envio,cliente,direccion,estado
# 001,Juan Pérez,Calle 12 #45,Entregado
# 002,María Gómez,Avenida 10 #33,En tránsito
# (... 3 registros más)
```

## 🎯 Screenshots de Evidencia Recomendados

1. **Terminal con compilación exitosa** (mvn clean compile)
2. **Logs de inicio de aplicación** (mvn exec:java)
3. **Respuesta de GET /envios** en navegador o Postman
4. **Postman Collection ejecutándose**
5. **OpenAPI documentation** en navegador
6. **Estructura de archivos** del proyecto

## ✅ Checklist de Validación

- [ ] Compilación sin errores
- [ ] Aplicación inicia correctamente
- [ ] API responde en puerto 9876
- [ ] CSV se procesa automáticamente
- [ ] Datos se transforman a JSON
- [ ] Endpoints REST funcionan
- [ ] OpenAPI válida
- [ ] Pruebas Postman pasan

## 🚀 Comando Rápido de Demostración

```bash
# Demo completa en 3 pasos:
mvn clean compile && mvn exec:java &
sleep 10
curl http://localhost:9876/envios
```

Este comando compila, ejecuta la app y prueba la API automáticamente.