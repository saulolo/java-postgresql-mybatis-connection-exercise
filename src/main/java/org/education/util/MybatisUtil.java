package org.education.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;

/**
 * Clase de utilidad para inicializar la factoría de sesiones de MyBatis.
 */
public class MybatisUtil {

    private static final Logger logger = LoggerFactory.getLogger(MybatisUtil.class);
    private static SqlSessionFactory sessionFactory;

    // Bloque estático para inicializar la factoría de sesiones una sola vez
    static {
        try (Reader reader = Resources.getResourceAsReader("mybatis-config.xml")) {
            sessionFactory = new SqlSessionFactoryBuilder().build(reader);
            logger.info("SqlSessionFactory inicializado correctamente.");
        } catch (IOException e) {
            logger.error("Error al leer el archivo de configuración de MyBatis.", e);
            throw new RuntimeException("Error en la inicialización de MybatisUtil.", e);
        }
    }

    /**
     * Retorna la instancia única de la factoría de sesiones.
     * @return La instancia de SqlSessionFactory.
     */
    public static SqlSessionFactory getSessionFactory() {
        return sessionFactory;
    }
}