import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import bd.ConexionDB;
import modelo.CitaMedica;
import modelo.Especialista;
import modelo.RegistroDiario;
import modelo.Usuaria;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = ConexionDB.conectar();
             Scanner scanner = new Scanner(System.in)) {
            if (conn != null) {
                System.out.println("Conexión establecida con SQLite.");

                int opcion = -1;
                while (opcion != 0) {
                    System.out.println("\n=== MIEMBARAZO MVP - MENÚ ===");
                    System.out.println("1. Listar registros diarios");
                    System.out.println("2. Añadir registro diario");
                    System.out.println("3. Actualizar registro diario");
                    System.out.println("4. Borrar registro diario");
                    System.out.println("5. Ver usuaria, especialistas y citas médicas");
                    System.out.println("0. Salir");
                    System.out.print("Elige una opción: ");

                    if (scanner.hasNextInt()) {
                        opcion = scanner.nextInt();
                        scanner.nextLine(); // Limpiar salto de línea

                        switch (opcion) {
                            case 1:
                                listarRegistrosDiarios(conn);
                                break;
                            case 2:
                                crearRegistroDesdeConsola(conn, scanner);
                                break;
                            case 3:
                                actualizarRegistroDesdeConsola(conn, scanner);
                                break;
                            case 4:
                                eliminarRegistroDesdeConsola(conn, scanner);
                                break;
                            case 5:
                                listarUsuarias(conn);
                                listarEspecialistas(conn);
                                listarCitasMedicas(conn);
                                break;
                            case 0:
                                System.out.println("Saliendo del programa. ¡Hasta luego!");
                                break;
                            default:
                                System.out.println("Opción no válida. Inténtalo de nuevo.");
                                break;
                        }
                    } else {
                        System.out.println("Por favor, introduce un número válido.");
                        scanner.nextLine(); // Limpiar entrada no numérica
                    }
                }
            } else {
                System.out.println("No se pudo conectar con la base de datos.");
            }
        } catch (SQLException e) {
            System.out.println("Error en base de datos: " + e.getMessage());
        }
    }

    private static void crearRegistroDesdeConsola(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Fecha (ej. 2026-11-25): ");
        String fecha = scanner.nextLine().trim();

        System.out.print("Estado de ánimo (1 a 5): ");
        if (!scanner.hasNextInt()) {
            System.out.println("El estado de ánimo debe ser un número.");
            scanner.nextLine();
            return;
        }
        int estadoAnimo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Síntomas: ");
        String sintomas = scanner.nextLine().trim();

        int nuevoId = obtenerSiguienteIdRegistro(conn);
        RegistroDiario nuevoRegistro = new RegistroDiario(nuevoId, fecha, estadoAnimo, sintomas, 1);
        insertarRegistroDiario(conn, nuevoRegistro);
    }

    private static void actualizarRegistroDesdeConsola(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("ID del registro diario a actualizar: ");
        if (!scanner.hasNextInt()) {
            System.out.println("El ID debe ser un número.");
            scanner.nextLine();
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nuevo estado de ánimo (1 a 5): ");
        if (!scanner.hasNextInt()) {
            System.out.println("El estado de ánimo debe ser un número.");
            scanner.nextLine();
            return;
        }
        int nuevoAnimo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nuevos síntomas: ");
        String nuevosSintomas = scanner.nextLine().trim();

        actualizarRegistroDiario(conn, id, nuevoAnimo, nuevosSintomas);
    }

    private static void eliminarRegistroDesdeConsola(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("ID del registro diario a borrar: ");
        if (!scanner.hasNextInt()) {
            System.out.println("El ID debe ser un número.");
            scanner.nextLine();
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        eliminarRegistroDiario(conn, id);
    }

    private static int obtenerSiguienteIdRegistro(Connection conn) throws SQLException {
        String sql = "SELECT COALESCE(MAX(id), 0) + 1 AS siguiente_id FROM registro_diario";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("siguiente_id");
            }
        }
        return 1;
    }

    private static void insertarUsuaria(Connection conn, Usuaria u) throws SQLException {
        String sql = "INSERT OR IGNORE INTO usuaria (id, nombre, email, semanas_gestacion) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, u.getId());
            pstmt.setString(2, u.getNombre());
            pstmt.setString(3, u.getEmail());
            pstmt.setInt(4, u.getSemanasGestacion());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Usuaria guardada en SQLite correctamente.");
            } else {
                System.out.println("La usuaria ya existía en la base de datos (no se duplicó).");
            }
        }
    }

    private static void listarUsuarias(Connection conn) throws SQLException {
        String sql = "SELECT id, nombre, email, semanas_gestacion FROM usuaria";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("--- Usuarias en la base de datos ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                int semanas = rs.getInt("semanas_gestacion");
                System.out.println("ID: " + id + " | Nombre: " + nombre + " | Email: " + email
                        + " | Semanas: " + semanas);
            }
        }
    }

    private static void insertarEspecialista(Connection conn, Especialista e) throws SQLException {
        String sql = "INSERT OR IGNORE INTO especialista (id, nombre, especialidad, telefono) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, e.getId());
            pstmt.setString(2, e.getNombre());
            pstmt.setString(3, e.getEspecialidad());
            pstmt.setString(4, e.getTelefono());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Especialista guardado en SQLite correctamente.");
            } else {
                System.out.println("El especialista ya existía en la base de datos (no se duplicó).");
            }
        }
    }

    private static void listarEspecialistas(Connection conn) throws SQLException {
        String sql = "SELECT id, nombre, especialidad, telefono FROM especialista";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("--- Especialistas en la base de datos ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String especialidad = rs.getString("especialidad");
                String telefono = rs.getString("telefono");
                System.out.println("ID: " + id + " | Nombre: " + nombre + " | Especialidad: " + especialidad
                        + " | Teléfono: " + telefono);
            }
        }
    }

    private static void insertarCitaMedica(Connection conn, CitaMedica c) throws SQLException {
        String sql = "INSERT OR IGNORE INTO cita_medica (id, fecha, hora, motivo, id_usuaria, id_especialista) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, c.getId());
            pstmt.setString(2, c.getFecha());
            pstmt.setString(3, c.getHora());
            pstmt.setString(4, c.getMotivo());
            pstmt.setInt(5, c.getIdUsuaria());
            pstmt.setInt(6, c.getIdEspecialista());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Cita médica guardada en SQLite correctamente.");
            } else {
                System.out.println("La cita médica ya existía en la base de datos (no se duplicó).");
            }
        }
    }

    private static void listarCitasMedicas(Connection conn) throws SQLException {
        String sql = "SELECT id, fecha, hora, motivo, id_usuaria, id_especialista FROM cita_medica";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("--- Citas médicas en la base de datos ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String fecha = rs.getString("fecha");
                String hora = rs.getString("hora");
                String motivo = rs.getString("motivo");
                int idUsuaria = rs.getInt("id_usuaria");
                int idEspecialista = rs.getInt("id_especialista");
                System.out.println("ID: " + id + " | Fecha: " + fecha + " | Hora: " + hora
                        + " | Motivo: " + motivo + " | Usuaria ID: " + idUsuaria
                        + " | Especialista ID: " + idEspecialista);
            }
        }
    }

    private static void insertarRegistroDiario(Connection conn, RegistroDiario r) throws SQLException {
        String sql = "INSERT OR IGNORE INTO registro_diario (id, fecha, estado_animo, sintomas, id_usuaria) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, r.getId());
            pstmt.setString(2, r.getFecha());
            pstmt.setInt(3, r.getEstadoAnimo());
            pstmt.setString(4, r.getSintomas());
            pstmt.setInt(5, r.getIdUsuaria());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Registro diario guardado en SQLite correctamente.");
            } else {
                System.out.println("El registro diario ya existía en la base de datos (no se duplicó).");
            }
        }
    }

    private static void listarRegistrosDiarios(Connection conn) throws SQLException {
        String sql = "SELECT id, fecha, estado_animo, sintomas, id_usuaria FROM registro_diario";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("--- Registros diarios en la base de datos ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String fecha = rs.getString("fecha");
                int estadoAnimo = rs.getInt("estado_animo");
                String sintomas = rs.getString("sintomas");
                int idUsuaria = rs.getInt("id_usuaria");
                System.out.println("ID: " + id + " | Fecha: " + fecha + " | Ánimo: " + estadoAnimo
                        + " | Síntomas: " + sintomas + " | Usuaria ID: " + idUsuaria);
            }
        }
    }

    private static void actualizarRegistroDiario(Connection conn, int id, int nuevoAnimo, String nuevosSintomas) throws SQLException {
        String sql = "UPDATE registro_diario SET estado_animo = ?, sintomas = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, nuevoAnimo);
            pstmt.setString(2, nuevosSintomas);
            pstmt.setInt(3, id);

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Registro diario actualizado correctamente.");
            } else {
                System.out.println("No se encontró ningún registro diario con ese ID.");
            }
        }
    }

    private static void eliminarRegistroDiario(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM registro_diario WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Registro diario eliminado correctamente.");
            } else {
                System.out.println("No se encontró ningún registro diario con ese ID.");
            }
        }
    }
}