package ejercicioclase;

import javax.swing.JOptionPane;
import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EjercicioClase {

    // Archivos
    private static final File EMPLEADOS_FILE = new File("empleados.txt");
    private static final File ZAPATOS_FILE = new File("zapatos.txt");

    public static void main(String[] args) {
        int opcionPrincipal = 0;
        do {
            try {
                opcionPrincipal = Integer.parseInt(JOptionPane.showInputDialog(
                        null,
                        "MENU PRINCIPAL\n\n" +
                                "1. Módulo Empleados (Altas/Bajas/Modificaciones/Planilla)\n" +
                                "2. Módulo Inventario - Zapatería (CRUD / Reportes)\n" +
                                "3. Salir",
                        "SISTEMA SECUENCIAL", JOptionPane.QUESTION_MESSAGE));
            } catch (Exception e) {
                opcionPrincipal = 0;
            }

            switch (opcionPrincipal) {
                case 1:
                    moduloEmpleados();
                    break;
                case 2:
                    moduloZapateria();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Saliendo. Hasta luego.", "Fin", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    if (opcionPrincipal != 0)
                        JOptionPane.showMessageDialog(null, "Opción inválida.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcionPrincipal != 3);
    }

    // MÓDULO EMPLEADOS (Ejercicio 1)

    private static void moduloEmpleados() {
        int opcion = 0;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(
                        null,
                        "MÓDULO EMPLEADOS - Los Goriones Amarillos S.A.\n\n" +
                                "1.- Crear/Agregar empleado\n" +
                                "2.- Lectura secuencial de empleados\n" +
                                "3.- Buscar empleado por DPI\n" +
                                "4.- Modificar empleado (por DPI)\n" +
                                "5.- Eliminar empleado (por DPI)\n" +
                                "6.- Generar planilla de pago (archivo)\n" +
                                "7.- Volver al menú principal",
                        "EMPLEADOS", JOptionPane.QUESTION_MESSAGE));
            } catch (Exception e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    agregarEmpleado();
                    break;
                case 2:
                    leerEmpleados();
                    break;
                case 3:
                    buscarEmpleadoPorDPI();
                    break;
                case 4:
                    modificarEmpleado();
                    break;
                case 5:
                    eliminarEmpleado();
                    break;
                case 6:
                    generarPlanilla();
                    break;
                case 7:
                    break;
                default:
                    if (opcion != 0)
                        JOptionPane.showMessageDialog(null, "Opción inválida.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 7);
    }

    private static void agregarEmpleado() {
        try {
            if (!EMPLEADOS_FILE.exists()) {
                EMPLEADOS_FILE.createNewFile();
            }
            String dpi = JOptionPane.showInputDialog(null, "Ingrese DPI:", "Alta Empleado", JOptionPane.QUESTION_MESSAGE);
            if (dpi == null || dpi.trim().isEmpty()) return;
            String nombre = JOptionPane.showInputDialog(null, "Nombre completo:", "Alta Empleado", JOptionPane.QUESTION_MESSAGE);
            if (nombre == null || nombre.trim().isEmpty()) return;
            String cargo = JOptionPane.showInputDialog(null, "Cargo:", "Alta Empleado", JOptionPane.QUESTION_MESSAGE);
            if (cargo == null) cargo = "";
            String salarioStr = JOptionPane.showInputDialog(null, "Salario mensual (ej: 3500.50):", "Alta Empleado", JOptionPane.QUESTION_MESSAGE);
            if (salarioStr == null || salarioStr.trim().isEmpty()) return;
            double salario;
            try {
                salario = Double.parseDouble(salarioStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Salario inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (FileWriter fw = new FileWriter(EMPLEADOS_FILE, true);
                 PrintWriter pw = new PrintWriter(fw)) {
                // Formato: DPI,Nombre,Cargo,Salario (cada uno en su línea)
                pw.println(dpi.trim());
                pw.println(nombre.trim());
                pw.println(cargo.trim());
                pw.println(String.valueOf(salario));
            }
            JOptionPane.showMessageDialog(null, "Empleado agregado correctamente.", "OK", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al escribir en el archivo de empleados.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void leerEmpleados() {
        if (!EMPLEADOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo empleados.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int registro = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(EMPLEADOS_FILE))) {
            while (true) {
                String rdpi = br.readLine();
                if (rdpi == null) break;
                String nombre = br.readLine();
                String cargo = br.readLine();
                String salarioStr = br.readLine();
                if (nombre == null || cargo == null || salarioStr == null) break;
                JOptionPane.showMessageDialog(null,
                        "DPI: " + rdpi +
                                "\nNombre: " + nombre +
                                "\nCargo: " + cargo +
                                "\nSalario mensual: Q" + salarioStr,
                        "Empleado No. " + registro, JOptionPane.INFORMATION_MESSAGE);
                registro++;
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static void buscarEmpleadoPorDPI() {
        if (!EMPLEADOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo empleados.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String dpiBuscar = JOptionPane.showInputDialog(null, "Ingrese el DPI a buscar:", "Buscar Empleado", JOptionPane.QUESTION_MESSAGE);
        if (dpiBuscar == null || dpiBuscar.trim().isEmpty()) return;
        boolean encontrado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(EMPLEADOS_FILE))) {
            while (true) {
                String rdpi = br.readLine();
                if (rdpi == null) break;
                String nombre = br.readLine();
                String cargo = br.readLine();
                String salarioStr = br.readLine();
                if (nombre == null || cargo == null || salarioStr == null) break;
                if (rdpi.equals(dpiBuscar.trim())) {
                    JOptionPane.showMessageDialog(null,
                            "Registro encontrado:\nDPI: " + rdpi +
                                    "\nNombre: " + nombre +
                                    "\nCargo: " + cargo +
                                    "\nSalario mensual: Q" + salarioStr,
                            "Resultado búsqueda", JOptionPane.INFORMATION_MESSAGE);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                JOptionPane.showMessageDialog(null, "No se encontró un registro con ese DPI.", "Sin resultados", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static void modificarEmpleado() {
        if (!EMPLEADOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo empleados.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String dpiModificar = JOptionPane.showInputDialog(null, "Ingrese el DPI del empleado a modificar:", "Modificar Empleado", JOptionPane.QUESTION_MESSAGE);
        if (dpiModificar == null || dpiModificar.trim().isEmpty()) return;
        File temp = new File("empleados_temp.txt");
        boolean modificado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(EMPLEADOS_FILE));
             PrintWriter pw = new PrintWriter(new FileWriter(temp))) {
            while (true) {
                String rdpi = br.readLine();
                if (rdpi == null) break;
                String nombre = br.readLine();
                String cargo = br.readLine();
                String salarioStr = br.readLine();
                if (nombre == null || cargo == null || salarioStr == null) break;

                if (rdpi.equals(dpiModificar.trim())) {
                    String nuevoNombre = JOptionPane.showInputDialog(null, "Nombre actual: " + nombre + "\nIngrese nuevo nombre (o deje igual):", nombre);
                    if (nuevoNombre == null) nuevoNombre = nombre;
                    String nuevoCargo = JOptionPane.showInputDialog(null, "Cargo actual: " + cargo + "\nIngrese nuevo cargo (o deje igual):", cargo);
                    if (nuevoCargo == null) nuevoCargo = cargo;
                    String nuevoSalarioStr = JOptionPane.showInputDialog(null, "Salario actual: " + salarioStr + "\nIngrese nuevo salario (o deje igual):", salarioStr);
                    if (nuevoSalarioStr == null || nuevoSalarioStr.trim().isEmpty()) nuevoSalarioStr = salarioStr;
                    // Validar número
                    try {
                        Double.parseDouble(nuevoSalarioStr);
                    } catch (NumberFormatException e) {
                        nuevoSalarioStr = salarioStr; // mantener el anterior
                    }
                    pw.println(rdpi);
                    pw.println(nuevoNombre.trim());
                    pw.println(nuevoCargo.trim());
                    pw.println(nuevoSalarioStr);
                    modificado = true;
                } else {
                    // copiar igual
                    pw.println(rdpi);
                    pw.println(nombre);
                    pw.println(cargo);
                    pw.println(salarioStr);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            if (modificado) {
                Files.delete(EMPLEADOS_FILE.toPath());
                Files.move(temp.toPath(), EMPLEADOS_FILE.toPath());
                JOptionPane.showMessageDialog(null, "Empleado modificado correctamente.", "OK", JOptionPane.INFORMATION_MESSAGE);
            } else {
                temp.delete();
                JOptionPane.showMessageDialog(null, "No se encontró un empleado con ese DPI.", "Sin cambios", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al reemplazar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void eliminarEmpleado() {
        if (!EMPLEADOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo empleados.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String dpiEliminar = JOptionPane.showInputDialog(null, "Ingrese el DPI del empleado a eliminar:", "Eliminar Empleado", JOptionPane.QUESTION_MESSAGE);
        if (dpiEliminar == null || dpiEliminar.trim().isEmpty()) return;
        File temp = new File("empleados_temp.txt");
        boolean eliminado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(EMPLEADOS_FILE));
             PrintWriter pw = new PrintWriter(new FileWriter(temp))) {
            while (true) {
                String rdpi = br.readLine();
                if (rdpi == null) break;
                String nombre = br.readLine();
                String cargo = br.readLine();
                String salarioStr = br.readLine();
                if (nombre == null || cargo == null || salarioStr == null) break;

                if (rdpi.equals(dpiEliminar.trim())) {
                    // omitimos la escritura => eliminado
                    eliminado = true;
                } else {
                    pw.println(rdpi);
                    pw.println(nombre);
                    pw.println(cargo);
                    pw.println(salarioStr);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            if (eliminado) {
                Files.delete(EMPLEADOS_FILE.toPath());
                Files.move(temp.toPath(), EMPLEADOS_FILE.toPath());
                JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente.", "OK", JOptionPane.INFORMATION_MESSAGE);
            } else {
                temp.delete();
                JOptionPane.showMessageDialog(null, "No se encontró un empleado con ese DPI.", "Sin cambios", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al reemplazar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Genera una planilla de pago simple:
     * - Lee todos los empleados
     * - Calcula deducciones: IGSS 4.83% (empleado) [ejemplo simple] y retención 5% (simulado)
     * - Guarda archivo planilla_YYYYMMDD.txt con formato legible
     */
    private static void generarPlanilla() {
        if (!EMPLEADOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados aún.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        List<String> lineasPlanilla = new ArrayList<>();
        lineasPlanilla.add("PLANILLA DE PAGO - Los Goriones Amarillos S.A.");
        String fecha = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
        lineasPlanilla.add("Fecha: " + fecha);
        lineasPlanilla.add("");
        lineasPlanilla.add(String.format("%-15s %-25s %-15s %-12s %-12s %-12s", "DPI", "Nombre", "Cargo", "Bruto", "Deducciones", "Neto"));

        double totalBruto = 0.0;
        double totalDeducciones = 0.0;
        double totalNeto = 0.0;

        try (BufferedReader br = new BufferedReader(new FileReader(EMPLEADOS_FILE))) {
            while (true) {
                String rdpi = br.readLine();
                if (rdpi == null) break;
                String nombre = br.readLine();
                String cargo = br.readLine();
                String salarioStr = br.readLine();
                if (nombre == null || cargo == null || salarioStr == null) break;
                double salario = 0.0;
                try {
                    salario = Double.parseDouble(salarioStr);
                } catch (NumberFormatException e) {
                    salario = 0.0;
                }
                // Deducciones simples: IGSS empleado 4.83% + retención 5% (ejemplo)
                double igss = salario * 0.0483;
                double retencion = salario * 0.05;
                double deducciones = igss + retencion;
                double neto = salario - deducciones;

                totalBruto += salario;
                totalDeducciones += deducciones;
                totalNeto += neto;

                lineasPlanilla.add(String.format("%-15s %-25s %-15s Q%-10.2f Q%-10.2f Q%-10.2f",
                        rdpi, truncate(nombre, 25), truncate(cargo, 15), salario, deducciones, neto));
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al leer empleados.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        lineasPlanilla.add("");
        lineasPlanilla.add(String.format("Totales: Bruto Q%.2f  | Deducciones Q%.2f  | Neto Q%.2f", totalBruto, totalDeducciones, totalNeto));

        // Guardar archivo de planilla
        String nombreArchivo = "planilla_" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) + ".txt";
        File planillaFile = new File(nombreArchivo);
        try (PrintWriter pw = new PrintWriter(new FileWriter(planillaFile))) {
            for (String l : lineasPlanilla) pw.println(l);
            JOptionPane.showMessageDialog(null, "Planilla generada: " + nombreArchivo, "OK", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al generar el archivo de planilla.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 3) + "..." : s;
    }

    // ---------------------------
    // MÓDULO ZAPATERÍA (Ejercicio 2)
    // ---------------------------
    private static void moduloZapateria() {
        int opcion = 0;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(
                        null,
                        "MÓDULO INVENTARIO - Zapatería La Paz S.A.\n\n" +
                                "1.- Agregar par de zapatos\n" +
                                "2.- Lectura secuencial de inventario\n" +
                                "3.- Buscar por ID\n" +
                                "4.- Modificar registro (por ID)\n" +
                                "5.- Eliminar registro (por ID)\n" +
                                "6.- Reportes (clasificaciones y totales)\n" +
                                "7.- Volver al menú principal",
                        "ZAPATERIA", JOptionPane.QUESTION_MESSAGE));
            } catch (Exception e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    agregarZapato();
                    break;
                case 2:
                    leerZapatos();
                    break;
                case 3:
                    buscarZapatoPorID();
                    break;
                case 4:
                    modificarZapato();
                    break;
                case 5:
                    eliminarZapato();
                    break;
                case 6:
                    ejecutarReportes();
                    break;
                case 7:
                    break;
                default:
                    if (opcion != 0)
                        JOptionPane.showMessageDialog(null, "Opción inválida.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 7);
    }

    /**
     * Formato por zapato (cada uno en su línea, en este orden):
     * ID
     * Tipo (Deportivo/Casual/Formal)
     * Categoría (Hombre/Mujer/Niño)
     * Talla (ej: 42)
     * Cantidad (pares disponibles)
     * Precio unitario (Q)
     */
    private static void agregarZapato() {
        try {
            if (!ZAPATOS_FILE.exists()) ZAPATOS_FILE.createNewFile();
            String id = JOptionPane.showInputDialog(null, "ID del par (ej: ZP001):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (id == null || id.trim().isEmpty()) return;
            String tipo = JOptionPane.showInputDialog(null, "Tipo (Deportivo/Casual/Formal):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (tipo == null) tipo = "";
            String categoria = JOptionPane.showInputDialog(null, "Categoría (Hombre/Mujer/Niño):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (categoria == null) categoria = "";
            String talla = JOptionPane.showInputDialog(null, "Talla (ej: 42):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (talla == null) talla = "";
            String cantidadStr = JOptionPane.showInputDialog(null, "Cantidad de pares (entero):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (cantidadStr == null || cantidadStr.trim().isEmpty()) return;
            int cantidad;
            try {
                cantidad = Integer.parseInt(cantidadStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Cantidad inválida.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String precioStr = JOptionPane.showInputDialog(null, "Precio unitario (ej: 299.99):", "Agregar Zapato", JOptionPane.QUESTION_MESSAGE);
            if (precioStr == null || precioStr.trim().isEmpty()) return;
            double precio;
            try {
                precio = Double.parseDouble(precioStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Precio inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try (PrintWriter pw = new PrintWriter(new FileWriter(ZAPATOS_FILE, true))) {
                pw.println(id.trim());
                pw.println(tipo.trim());
                pw.println(categoria.trim());
                pw.println(talla.trim());
                pw.println(String.valueOf(cantidad));
                pw.println(String.valueOf(precio));
            }
            JOptionPane.showMessageDialog(null, "Registro de zapato agregado.", "OK", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al escribir en el archivo de zapatos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void leerZapatos() {
        if (!ZAPATOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo zapatos.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int reg = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(ZAPATOS_FILE))) {
            while (true) {
                String id = br.readLine();
                if (id == null) break;
                String tipo = br.readLine();
                String categoria = br.readLine();
                String talla = br.readLine();
                String cantidad = br.readLine();
                String precio = br.readLine();
                if (tipo == null || categoria == null || talla == null || cantidad == null || precio == null) break;
                JOptionPane.showMessageDialog(null,
                        "ID: " + id +
                                "\nTipo: " + tipo +
                                "\nCategoría: " + categoria +
                                "\nTalla: " + talla +
                                "\nCantidad: " + cantidad +
                                "\nPrecio unitario: Q" + precio,
                        "Registro No. " + reg, JOptionPane.INFORMATION_MESSAGE);
                reg++;
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static void buscarZapatoPorID() {
        if (!ZAPATOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo zapatos.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String idBuscar = JOptionPane.showInputDialog(null, "Ingrese el ID a buscar:", "Buscar Zapato", JOptionPane.QUESTION_MESSAGE);
        if (idBuscar == null || idBuscar.trim().isEmpty()) return;
        boolean encontrado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(ZAPATOS_FILE))) {
            while (true) {
                String id = br.readLine();
                if (id == null) break;
                String tipo = br.readLine();
                String categoria = br.readLine();
                String talla = br.readLine();
                String cantidad = br.readLine();
                String precio = br.readLine();
                if (tipo == null || categoria == null || talla == null || cantidad == null || precio == null) break;
                if (id.equals(idBuscar.trim())) {
                    JOptionPane.showMessageDialog(null,
                            "ID: " + id +
                                    "\nTipo: " + tipo +
                                    "\nCategoría: " + categoria +
                                    "\nTalla: " + talla +
                                    "\nCantidad: " + cantidad +
                                    "\nPrecio unitario: Q" + precio,
                            "Resultado búsqueda", JOptionPane.INFORMATION_MESSAGE);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) JOptionPane.showMessageDialog(null, "No se encontró un registro con ese ID.", "Sin resultados", JOptionPane.WARNING_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private static void modificarZapato() {
        if (!ZAPATOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo zapatos.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String idModificar = JOptionPane.showInputDialog(null, "Ingrese el ID del registro a modificar:", "Modificar Zapato", JOptionPane.QUESTION_MESSAGE);
        if (idModificar == null || idModificar.trim().isEmpty()) return;
        File temp = new File("zapatos_temp.txt");
        boolean modificado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(ZAPATOS_FILE));
             PrintWriter pw = new PrintWriter(new FileWriter(temp))) {
            while (true) {
                String id = br.readLine();
                if (id == null) break;
                String tipo = br.readLine();
                String categoria = br.readLine();
                String talla = br.readLine();
                String cantidadStr = br.readLine();
                String precioStr = br.readLine();
                if (tipo == null || categoria == null || talla == null || cantidadStr == null || precioStr == null) break;

                if (id.equals(idModificar.trim())) {
                    String nuevoTipo = JOptionPane.showInputDialog(null, "Tipo actual: " + tipo + "\nIngrese nuevo tipo (o deje igual):", tipo);
                    if (nuevoTipo == null) nuevoTipo = tipo;
                    String nuevaCategoria = JOptionPane.showInputDialog(null, "Categoría actual: " + categoria + "\nIngrese nueva categoría (o deje igual):", categoria);
                    if (nuevaCategoria == null) nuevaCategoria = categoria;
                    String nuevaTalla = JOptionPane.showInputDialog(null, "Talla actual: " + talla + "\nIngrese nueva talla (o deje igual):", talla);
                    if (nuevaTalla == null) nuevaTalla = talla;
                    String nuevaCantidadStr = JOptionPane.showInputDialog(null, "Cantidad actual: " + cantidadStr + "\nIngrese nueva cantidad (o deje igual):", cantidadStr);
                    if (nuevaCantidadStr == null || nuevaCantidadStr.trim().isEmpty()) nuevaCantidadStr = cantidadStr;
                    try {
                        Integer.parseInt(nuevaCantidadStr);
                    } catch (NumberFormatException e) {
                        nuevaCantidadStr = cantidadStr;
                    }
                    String nuevoPrecioStr = JOptionPane.showInputDialog(null, "Precio actual: " + precioStr + "\nIngrese nuevo precio (o deje igual):", precioStr);
                    if (nuevoPrecioStr == null || nuevoPrecioStr.trim().isEmpty()) nuevoPrecioStr = precioStr;
                    try {
                        Double.parseDouble(nuevoPrecioStr);
                    } catch (NumberFormatException e) {
                        nuevoPrecioStr = precioStr;
                    }
                    pw.println(id);
                    pw.println(nuevoTipo.trim());
                    pw.println(nuevaCategoria.trim());
                    pw.println(nuevaTalla.trim());
                    pw.println(nuevaCantidadStr);
                    pw.println(nuevoPrecioStr);
                    modificado = true;
                } else {
                    pw.println(id);
                    pw.println(tipo);
                    pw.println(categoria);
                    pw.println(talla);
                    pw.println(cantidadStr);
                    pw.println(precioStr);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            if (modificado) {
                Files.delete(ZAPATOS_FILE.toPath());
                Files.move(temp.toPath(), ZAPATOS_FILE.toPath());
                JOptionPane.showMessageDialog(null, "Registro modificado correctamente.", "OK", JOptionPane.INFORMATION_MESSAGE);
            } else {
                temp.delete();
                JOptionPane.showMessageDialog(null, "No se encontró un registro con ese ID.", "Sin cambios", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al reemplazar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void eliminarZapato() {
        if (!ZAPATOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo zapatos.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String idEliminar = JOptionPane.showInputDialog(null, "Ingrese el ID del registro a eliminar:", "Eliminar Zapato", JOptionPane.QUESTION_MESSAGE);
        if (idEliminar == null || idEliminar.trim().isEmpty()) return;
        File temp = new File("zapatos_temp.txt");
        boolean eliminado = false;
        try (BufferedReader br = new BufferedReader(new FileReader(ZAPATOS_FILE));
             PrintWriter pw = new PrintWriter(new FileWriter(temp))) {
            while (true) {
                String id = br.readLine();
                if (id == null) break;
                String tipo = br.readLine();
                String categoria = br.readLine();
                String talla = br.readLine();
                String cantidadStr = br.readLine();
                String precioStr = br.readLine();
                if (tipo == null || categoria == null || talla == null || cantidadStr == null || precioStr == null) break;

                if (id.equals(idEliminar.trim())) {
                    eliminado = true;
                } else {
                    pw.println(id);
                    pw.println(tipo);
                    pw.println(categoria);
                    pw.println(talla);
                    pw.println(cantidadStr);
                    pw.println(precioStr);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            if (eliminado) {
                Files.delete(ZAPATOS_FILE.toPath());
                Files.move(temp.toPath(), ZAPATOS_FILE.toPath());
                JOptionPane.showMessageDialog(null, "Registro eliminado correctamente.", "OK", JOptionPane.INFORMATION_MESSAGE);
            } else {
                temp.delete();
                JOptionPane.showMessageDialog(null, "No se encontró un registro con ese ID.", "Sin cambios", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al reemplazar el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Reportes solicitados
    private static void ejecutarReportes() {
        if (!ZAPATOS_FILE.exists()) {
            JOptionPane.showMessageDialog(null, "Aún no existe el archivo zapatos.txt", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Estructuras acumuladoras
        int deportivo = 0, casual = 0, formal = 0;
        int hombre = 0, mujer = 0, nino = 0;
        int paresHombre = 0, paresMujer = 0, paresNino = 0;
        double valorTotal = 0.0;

        try (BufferedReader br = new BufferedReader(new FileReader(ZAPATOS_FILE))) {
            while (true) {
                String id = br.readLine();
                if (id == null) break;
                String tipo = br.readLine();
                String categoria = br.readLine();
                String talla = br.readLine();
                String cantidadStr = br.readLine();
                String precioStr = br.readLine();
                if (tipo == null || categoria == null || talla == null || cantidadStr == null || precioStr == null) break;

                int cantidad = 0;
                double precio = 0.0;
                try {
                    cantidad = Integer.parseInt(cantidadStr);
                } catch (NumberFormatException e) {
                    cantidad = 0;
                }
                try {
                    precio = Double.parseDouble(precioStr);
                } catch (NumberFormatException e) {
                    precio = 0.0;
                }

                // Clasificación por tipo
                String tipoLower = tipo.trim().toLowerCase();
                if (tipoLower.contains("deport")) deportivo += cantidad;
                else if (tipoLower.contains("casu")) casual += cantidad;
                else if (tipoLower.contains("formal")) formal += cantidad;

                // Clasificación por categoría
                String catLower = categoria.trim().toLowerCase();
                if (catLower.startsWith("h")) {
                    hombre += cantidad;
                    paresHombre += cantidad;
                } else if (catLower.startsWith("m")) {
                    mujer += cantidad;
                    paresMujer += cantidad;
                } else if (catLower.startsWith("n") || catLower.contains("ni")) {
                    nino += cantidad;
                    paresNino += cantidad;
                }

                valorTotal += (cantidad * precio);
            }

            StringBuilder sb = new StringBuilder();
            sb.append("REPORTES - Inventario Zapatería La Paz S.A.\n\n");
            sb.append("Clasificación por tipo (pares totales):\n");
            sb.append(String.format("Deportivo: %d pares\n", deportivo));
            sb.append(String.format("Casual: %d pares\n", casual));
            sb.append(String.format("Formal: %d pares\n\n", formal));

            sb.append("Clasificación por categoría (pares totales):\n");
            sb.append(String.format("Hombre: %d pares\n", paresHombre));
            sb.append(String.format("Mujer: %d pares\n", paresMujer));
            sb.append(String.format("Niño: %d pares\n\n", paresNino));

            sb.append(String.format("Total pares para caballero: %d\n", paresHombre));
            sb.append(String.format("Total pares para dama: %d\n", paresMujer));
            sb.append(String.format("Total pares para niño: %d\n\n", paresNino));

            sb.append(String.format("Valor total del inventario: Q%.2f\n", valorTotal));

            // Mostrar en JOptionPane (si muy largo, mostrar por partes)
            JOptionPane.showMessageDialog(null, sb.toString(), "REPORTES INVENTARIO", JOptionPane.INFORMATION_MESSAGE);

            // Además generar un archivo resumen
            String nombreArchivo = "reporte_inventario_" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) + ".txt";
            try (PrintWriter pw = new PrintWriter(new FileWriter(new File(nombreArchivo)))) {
                pw.println("REPORTE INVENTARIO - Zapatería La Paz S.A.");
                pw.println("Fecha: " + LocalDate.now().format(DateTimeFormatter.ISO_DATE));
                pw.println("");
                pw.println(sb.toString());
            } catch (IOException ex) {
                // Si no se puede generar el archivo, no es crítico
            }

        } catch (IOException ex) {
            Logger.getLogger(EjercicioClase.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error al leer el archivo de inventario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
