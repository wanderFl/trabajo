package com.ecologistics.routes;

import com.ecologistics.model.Envio;
import com.ecologistics.service.EnvioService;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Ruta API REST para EcoLogistics S.A.
 * Expone endpoints para consultar y gestionar envíos:
 * - GET /envios: Lista todos los envíos
 * - GET /envios/{id}: Obtiene un envío específico
 * - POST /envios: Crea un nuevo envío
 */
public class ApiRoute extends RouteBuilder {

    private static final Logger logger = LoggerFactory.getLogger(ApiRoute.class);
    private final EnvioService envioService;

    public ApiRoute() {
        this.envioService = EnvioService.getInstance();
    }

    @Override
    public void configure() throws Exception {

        // Configuración del servidor REST
        restConfiguration()
                .component("undertow")
                .host("localhost")
                .port(9876)
                .enableCORS(true);

        // Definición de la API REST
        rest("/envios")
                .description("Operaciones sobre envíos")

                // GET /envios - Obtener todos los envíos
                .get()
                .description("Obtiene la lista de todos los envíos")
                .to("direct:getAllEnvios")

                // GET /envios/{id} - Obtener envío por ID
                .get("/{id}")
                .description("Obtiene un envío específico por su ID")
                .to("direct:getEnvioById")

                // POST /envios - Crear nuevo envío
                .post()
                .description("Crea un nuevo envío")
                .to("direct:createEnvio");

        // GET /envios - Obtener todos los envíos
        from("direct:getAllEnvios")
                .routeId("get-all-envios")
                .log("[API] GET /envios - Consultando todos los envíos")
                .process(exchange -> {
                    List<Envio> envios = envioService.obtenerTodosLosEnvios();
                    exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 200);
                    exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
                    exchange.getIn().setBody(envios);
                    logger.info("[API] GET /envios - Respuesta exitosa con {} envíos", envios.size());
                });

        // GET /envios/{id} - Obtener envío por ID
        from("direct:getEnvioById")
                .routeId("get-envio-by-id")
                .log("[API] GET /envios/${header.id} - Consultando envío específico")
                .process(exchange -> {
                    String envioId = exchange.getIn().getHeader("id", String.class);
                    Optional<Envio> envio = envioService.obtenerEnvioPorId(envioId);

                    if (envio.isPresent()) {
                        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 200);
                        exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
                        exchange.getIn().setBody(envio.get());
                        logger.info("[API] GET /envios/{} - Envío encontrado", envioId);
                    } else {
                        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 404);
                        exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
                        exchange.getIn().setBody("{\"error\":\"Envío no encontrado\"}");
                        logger.warn("[API] GET /envios/{} - Envío no encontrado", envioId);
                    }
                });

        // POST /envios - Crear nuevo envío
        from("direct:createEnvio")
                .routeId("create-envio")
                .log("[API] POST /envios - Creando nuevo envío")
                .process(exchange -> {
                    String jsonBody = exchange.getIn().getBody(String.class);
                    logger.info("[API] Datos recibidos: {}", jsonBody);

                    // Parse simple del JSON
                    Envio nuevoEnvio = parseEnvio(jsonBody);

                    if (envioService.existeEnvio(nuevoEnvio.getIdEnvio())) {
                        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 409);
                        exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
                        exchange.getIn().setBody("{\"error\":\"Envío ya existe\"}");
                        return;
                    }

                    Envio envioCreado = envioService.agregarEnvio(nuevoEnvio);
                    exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 201);
                    exchange.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
                    exchange.getIn().setBody(envioCreado);
                    logger.info("[API] POST /envios - Envío creado: {}", envioCreado.getIdEnvio());
                });
    }

    private Envio parseEnvio(String json) {
        // Parser simple sin dependencias externas
        String cleaned = json.replaceAll("[{}\"\\s]", "");
        String[] pairs = cleaned.split(",");

        Envio envio = new Envio();
        for (String pair : pairs) {
            String[] keyValue = pair.split(":");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim();
                String value = keyValue[1].trim();

                switch (key) {
                    case "id_envio":
                    case "idEnvio":
                        envio.setIdEnvio(value);
                        break;
                    case "cliente":
                        envio.setCliente(value);
                        break;
                    case "direccion":
                        envio.setDireccion(value);
                        break;
                    case "estado":
                        envio.setEstado(value);
                        break;
                }
            }
        }
        return envio;
    }
}