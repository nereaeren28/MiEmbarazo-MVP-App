package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionDB {
    private static final String URL = "jdbc:sqlite:miembarazo.db";

    public static Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);

            try (Statement pragmaStmt = conn.createStatement()) {
                pragmaStmt.execute("PRAGMA foreign_keys = ON;");
            }

            crearTablasSiNoExisten(conn);
            insertarDatosInicialesSiNoExisten(conn);
        } catch (SQLException e) {
            System.out.println("Error al conectar con SQLite: " + e.getMessage());
        }
        return conn;
    }

    private static void crearTablasSiNoExisten(Connection conn) throws SQLException {
        String sqlUsuaria = """
                CREATE TABLE IF NOT EXISTS usuaria (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    email TEXT NOT NULL,
                    semanas_gestacion INTEGER NOT NULL
                );
                """;

        String sqlEspecialista = """
                CREATE TABLE IF NOT EXISTS especialista (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    especialidad TEXT NOT NULL,
                    telefono TEXT NOT NULL
                );
                """;

        String sqlCitaMedica = """
                CREATE TABLE IF NOT EXISTS cita_medica (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    fecha TEXT NOT NULL,
                    hora TEXT NOT NULL,
                    motivo TEXT NOT NULL,
                    id_usuaria INTEGER NOT NULL,
                    id_especialista INTEGER NOT NULL,
                    FOREIGN KEY (id_usuaria) REFERENCES usuaria(id),
                    FOREIGN KEY (id_especialista) REFERENCES especialista(id)
                );
                """;

        String sqlRegistroDiario = """
                CREATE TABLE IF NOT EXISTS registro_diario (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    fecha TEXT NOT NULL,
                    estado_animo INTEGER NOT NULL,
                    sintomas TEXT,
                    id_usuaria INTEGER NOT NULL,
                    FOREIGN KEY (id_usuaria) REFERENCES usuaria(id)
                );
                """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuaria);
            stmt.execute(sqlEspecialista);
            stmt.execute(sqlCitaMedica);
            stmt.execute(sqlRegistroDiario);
        }
    }

    private static void insertarDatosInicialesSiNoExisten(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("""
                    INSERT OR IGNORE INTO usuaria (id, nombre, email, semanas_gestacion)
                    VALUES (1, 'María López', 'maria@ejemplo.com', 24);
                    """);

            stmt.execute("""
                    INSERT OR IGNORE INTO especialista (id, nombre, especialidad, telefono)
                    VALUES (1, 'Dra. Laura Gómez', 'Ginecología y Obstetricia', '600123456');
                    """);

            stmt.execute("""
                    INSERT OR IGNORE INTO cita_medica (id, fecha, hora, motivo, id_usuaria, id_especialista)
                    VALUES (1, '2026-12-18', '10:30', 'Revisión segundo trimestre', 1, 1);
                    """);
        }
    }
}