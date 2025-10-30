# Proyecto EcoLogistics - Integración CSV a API

Un proyecto simple que lee un CSV de envíos y lo expone como API REST.

## ¿Qué hace?

- Lee un archivo `envios.csv`
- Transforma los datos a JSON
- Los expone en una API REST en el puerto 9876

## Requisitos

- Java 17
- Maven

## Cómo ejecutar

1. Compilar:
```bash
mvn clean compile
```

2. Ejecutar:
```bash
mvn exec:java
```

3. La aplicación arranca en `http://localhost:9876`

## Archivos importantes

- `envios.csv` - Datos de prueba
- `src/main/java/com/ecologistics/App.java` - Aplicación principal
- `openapi.yaml` - Documentación de la API
- `postman_collection.json` - Pruebas

## API Endpoints

| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/envios` | Ver todos los envíos |
| GET | `/envios/{id}` | Ver un envío específico |
| POST | `/envios` | Crear nuevo envío |

## Ejemplos

### Ver todos los envíos
```bash
curl http://localhost:9876/envios
```

### Ver un envío específico
```bash
curl http://localhost:9876/envios/001
```

### Crear un envío
```bash
curl -X POST http://localhost:9876/envios \
  -H "Content-Type: application/json" \
  -d '{"idEnvio":"006","cliente":"Juan Test","direccion":"Calle 123","estado":"Pendiente"}'
```

## Logs que verás

Cuando ejecutes la aplicación verás logs como estos:

```
🚛 ECOLOGISTICS S.A. - SISTEMA DE INTEGRACIÓN 🚛
✅ Rutas de integración configuradas
🌐 API REST disponible en: http://localhost:9876/envios
Starting Undertow server on http://localhost:9876
Routes startup (total:4 rest-dsl:3)
```

## Validación

Para comprobar que funciona:

1. Ejecuta la aplicación
2. Ve a `http://localhost:9876/envios` en tu navegador
3. Deberías ver los datos del CSV en formato JSON
4. Usa las pruebas de Postman en `postman_collection.json`

## Problemas comunes

- **Puerto ocupado**: Cambia el puerto en `ApiRoute.java`
- **Java no encontrado**: Verifica que tengas Java 17
- **Maven no funciona**: Asegúrate que Maven esté en el PATH

---

Proyecto simple de integración con Apache Camel para transformar CSV a API REST.