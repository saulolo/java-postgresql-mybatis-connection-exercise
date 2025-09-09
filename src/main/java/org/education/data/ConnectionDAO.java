package org.education.data;

/**
 * Interfaz que define el contrato para las operaciones de conexión y acceso a datos.
 */
public interface ConnectionDAO {

    /**
     * Obtiene la versión del servidor de la base de datos PostgreSQL.
     *
     * @return La versión de PostgreSQL como una cadena de texto.
     */
    String getVersionPostgresql();
}
