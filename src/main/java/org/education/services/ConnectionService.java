package org.education.services;

import org.apache.ibatis.session.SqlSession;
import org.education.data.ConnectionDAO;
import org.education.util.MybatisUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Clase de servicio que implementa la lógica de negocio para la conexión a la base de datos.
 */
public class ConnectionService implements ConnectionDAO {

    private static final Logger logger = LoggerFactory.getLogger(ConnectionService.class);


    /**
     * Obtiene la versión del servidor de PostgreSQL a través de MyBatis.
     * <p>
     * Utiliza un {@code SqlSession} para ejecutar una consulta definida en un archivo mapper
     * y retorna la versión de la base de datos. Garantiza el cierre del recurso
     * con un bloque try-with-resources.
     * </p>
     * @return La versión de PostgreSQL como una cadena de texto.
     * @throws RuntimeException si ocurre un error al obtener la sesión de MyBatis
     * o al ejecutar la consulta.
     */
    @Override
    public String getVersionPostgresql() {
        try (SqlSession session = MybatisUtil.getSessionFactory().openSession()) {
            return session.selectOne("postgresqlVersion");
        } catch (Exception e) {
            logger.error("Error al obtener la versión de PostgreSQL.", e);
            throw new RuntimeException("Error al conectar con la base de datos", e);
        }
    }
}
