package com.ecologistics.routes;

import com.ecologistics.model.Envio;
import com.ecologistics.service.EnvioService;
import org.apache.camel.builder.RouteBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ruta de procesamiento de archivos para EcoLogistics S.A.
 * 
 * Implementa el patrón File Transfer:
 * 1. Lee archivos CSV desde la carpeta 'input'
 * 2. Transforma los datos CSV a objetos Envio
 * 3. Almacena los envíos en el servicio en memoria
 */
public class FileRoute extends RouteBuilder {

    private static final Logger logger = LoggerFactory.getLogger(FileRoute.class);
    private final EnvioService envioService;

    public FileRoute() {
        this.envioService = EnvioService.getInstance();
    }

    @Override
    public void configure() throws Exception {

        // Ruta para procesar archivos CSV
        from("file:input?noop=true&delay=10000&initialDelay=2000&idempotent=true")
                .routeId("csv-file-processor")
                .log("[FILE] Archivo detectado: ${header.CamelFileName}")
                .choice()
                .when(header("CamelFileName").endsWith(".csv"))
                .log("[FILE] Procesando archivo CSV: ${header.CamelFileName}")
                .process(exchange -> {
                    String fileName = exchange.getIn().getHeader("CamelFileName", String.class);
                    String csvContent = exchange.getIn().getBody(String.class);

                    logger.info("[FILE] Iniciando procesamiento de: {}", fileName);
                    logger.info("[FILE] Contenido del archivo:");
                    logger.info("{}", csvContent);

                    // Procesar líneas del CSV
                    String[] lines = csvContent.split("\n");
                    int enviosProcessed = 0;

                    for (int i = 1; i < lines.length; i++) { // Saltar header
                        String line = lines[i].trim();
                        if (!line.isEmpty()) {
                            try {
                                Envio envio = parseCSVLine(line);
                                if (envio != null && envio.getIdEnvio() != null) {
                                    if (!envioService.existeEnvio(envio.getIdEnvio())) {
                                        envioService.agregarEnvio(envio);
                                        enviosProcessed++;
                                        logger.info("[FILE] Envío procesado: {} - {}",
                                                envio.getIdEnvio(), envio.getCliente());
                                    }
                                }
                            } catch (Exception e) {
                                logger.warn("[FILE] Error procesando línea {}: {} - {}",
                                        i + 1, line, e.getMessage());
                            }
                        }
                    }

                    logger.info("[FILE] ✅ Archivo {} procesado exitosamente", fileName);
                    logger.info("[FILE] 📊 Total envíos procesados: {}", enviosProcessed);
                    logger.info("[FILE] 📊 Total envíos en sistema: {}", envioService.contarEnvios());
                    logger.info("[FILE] 🔄 Continuando monitoreo de archivos...");

                    exchange.getIn().setBody("Archivo procesado: " + enviosProcessed + " envíos");
                })
                .otherwise()
                .log("[FILE] ⚠️  Archivo ignorado (no es CSV): ${header.CamelFileName}")
                .end();
    }

    /**
     * Convierte una línea CSV en un objeto Envio
     */
    private Envio parseCSVLine(String csvLine) {
        try {
            String[] fields = csvLine.split(",");
            if (fields.length >= 4) {
                Envio envio = new Envio();
                envio.setIdEnvio(fields[0].trim());
                envio.setCliente(fields[1].trim());
                envio.setDireccion(fields[2].trim());
                envio.setEstado(fields[3].trim());
                return envio;
            }
        } catch (Exception e) {
            logger.error("[FILE] Error parsing CSV line: {}", csvLine, e);
        }
        return null;
    }
}