package com.ecologistics.service;

import com.ecologistics.model.Envio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Servicio para gestionar envíos en memoria.
 * Implementa un repositorio simple en memoria para almacenar y consultar
 * envíos.
 */
public class EnvioService {

    private static final Logger logger = LoggerFactory.getLogger(EnvioService.class);
    private static EnvioService instance;
    private final Map<String, Envio> enviosMap;

    private EnvioService() {
        this.enviosMap = new HashMap<>();
        logger.info("[INIT] Servicio de envíos inicializado");
    }

    /**
     * Obtiene la instancia única del servicio (patrón Singleton)
     */
    public static synchronized EnvioService getInstance() {
        if (instance == null) {
            instance = new EnvioService();
        }
        return instance;
    }

    /**
     * Agrega un nuevo envío al repositorio
     */
    public Envio agregarEnvio(Envio envio) {
        if (envio == null || envio.getIdEnvio() == null) {
            throw new IllegalArgumentException("El envío y su ID no pueden ser nulos");
        }

        enviosMap.put(envio.getIdEnvio(), envio);
        logger.info("[CREATE] Envío agregado: ID={}, Cliente={}",
                envio.getIdEnvio(), envio.getCliente());
        return envio;
    }

    /**
     * Obtiene todos los envíos
     */
    public List<Envio> obtenerTodosLosEnvios() {
        List<Envio> envios = new ArrayList<>(enviosMap.values());
        logger.info("[READ] Consultando todos los envíos. Total: {}", envios.size());
        return envios;
    }

    /**
     * Obtiene un envío por su ID
     */
    public Optional<Envio> obtenerEnvioPorId(String id) {
        if (id == null || id.trim().isEmpty()) {
            logger.warn("[READ] ID de envío inválido: {}", id);
            return Optional.empty();
        }

        Envio envio = enviosMap.get(id.trim());
        if (envio != null) {
            logger.info("[READ] Envío encontrado: ID={}, Cliente={}",
                    envio.getIdEnvio(), envio.getCliente());
        } else {
            logger.warn("[READ] Envío no encontrado con ID: {}", id);
        }

        return Optional.ofNullable(envio);
    }

    /**
     * Actualiza un envío existente
     */
    public Optional<Envio> actualizarEnvio(String id, Envio envioActualizado) {
        if (id == null || envioActualizado == null) {
            return Optional.empty();
        }

        if (enviosMap.containsKey(id)) {
            envioActualizado.setIdEnvio(id);
            enviosMap.put(id, envioActualizado);
            logger.info("[UPDATE] Envío actualizado: ID={}, Cliente={}",
                    id, envioActualizado.getCliente());
            return Optional.of(envioActualizado);
        }

        logger.warn("[UPDATE] No se pudo actualizar. Envío no encontrado con ID: {}", id);
        return Optional.empty();
    }

    /**
     * Elimina un envío por su ID
     */
    public boolean eliminarEnvio(String id) {
        if (id == null) {
            return false;
        }

        Envio envioEliminado = enviosMap.remove(id);
        if (envioEliminado != null) {
            logger.info("[DELETE] Envío eliminado: ID={}, Cliente={}",
                    id, envioEliminado.getCliente());
            return true;
        }

        logger.warn("[DELETE] No se pudo eliminar. Envío no encontrado con ID: {}", id);
        return false;
    }

    /**
     * Obtiene el número total de envíos
     */
    public int contarEnvios() {
        return enviosMap.size();
    }

    /**
     * Limpia todos los envíos (útil para testing)
     */
    public void limpiarTodosLosEnvios() {
        int cantidadAnterior = enviosMap.size();
        enviosMap.clear();
        logger.info("[CLEAR] Se eliminaron {} envíos del repositorio", cantidadAnterior);
    }

    /**
     * Verifica si existe un envío con el ID dado
     */
    public boolean existeEnvio(String id) {
        return id != null && enviosMap.containsKey(id);
    }
}