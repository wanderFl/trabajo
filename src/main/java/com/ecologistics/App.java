package com.ecologistics;

import com.ecologistics.routes.ApiRoute;
import com.ecologistics.routes.FileRoute;
import org.apache.camel.main.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Aplicación principal de EcoLogistics S.A.
 * 
 * Sistema de integración que:
 * 1. Lee archivos CSV de envíos desde la carpeta local
 * 2. Transforma los datos a formato JSON
 * 3. Expone una API REST para consultar y gestionar envíos
 * 
 * @author Equipo de Arquitectura EcoLogistics
 * @version 1.0.0
 */
public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) throws Exception {
        logger.info("=================================================");
        logger.info("🚛 ECOLOGISTICS S.A. - SISTEMA DE INTEGRACIÓN 🚛");
        logger.info("=================================================");
        logger.info("Iniciando aplicación de integración de envíos...");

        Main main = new Main();

        try {
            // Configurar para que NO se cierre automáticamente
            main.configure().setDurationMaxSeconds(-1); // -1 = sin límite de tiempo

            // Configurar rutas de integración
            main.configure().addRoutesBuilder(new FileRoute());
            main.configure().addRoutesBuilder(new ApiRoute());

            logger.info("✅ Rutas de integración configuradas:");
            logger.info("   📄 FileRoute - Procesamiento de archivos CSV");
            logger.info("   🌐 ApiRoute - API REST (puerto 9876)");
            logger.info("=================================================");
            logger.info("🔄 Aplicación iniciada. Presiona Ctrl+C para detener...");
            logger.info("📁 Monitoreando carpeta 'input' para archivos CSV...");
            logger.info("🌐 API REST disponible en: http://localhost:9876/envios");
            logger.info("⏰ La aplicación se ejecutará indefinidamente");

            // Iniciar Apache Camel (se mantiene corriendo)
            main.run(args);

        } catch (Exception e) {
            logger.error("❌ Error al iniciar la aplicación: {}", e.getMessage(), e);
            throw e;
        }
    }
}