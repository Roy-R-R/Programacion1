/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mantenimientovehicularmr;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RoyRo
 */
public class MantenimientoVehicularmr {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner entrada = new Scanner(System.in);

    // Arreglos dinamicos para los vehiculos
    static ArrayList<Integer> idVehiculos = new ArrayList<>();
    static ArrayList<String> placas = new ArrayList<>();
    static ArrayList<String> marcas = new ArrayList<>();
    static ArrayList<String> modelos = new ArrayList<>();
    static ArrayList<Integer> anios = new ArrayList<>();
    static ArrayList<Integer> kilometrajes = new ArrayList<>();
    static ArrayList<String> estadosVehiculo = new ArrayList<>();

    // Arreglos dinamicos para los mantenimientos
    static ArrayList<Integer> idMantenimientos = new ArrayList<>();
    static ArrayList<String> placaMantenimiento = new ArrayList<>();
    static ArrayList<String> tiposMantenimiento = new ArrayList<>();
    static ArrayList<String> servicios = new ArrayList<>();
    static ArrayList<String> descripciones = new ArrayList<>();
    static ArrayList<Double> costos = new ArrayList<>();
    static ArrayList<Integer> kilometrajeMantenimiento = new ArrayList<>();
    static ArrayList<String> fechas = new ArrayList<>();

    // Arreglos dinamicos para el combustible
    static ArrayList<String> placaCombustible = new ArrayList<>();
    static ArrayList<Double> litros = new ArrayList<>();
    static ArrayList<Double> costoCombustible = new ArrayList<>();
    static ArrayList<Integer> kmAnterior = new ArrayList<>();
    static ArrayList<Integer> kmActual = new ArrayList<>();

    static int siguienteVehiculo = 1;
    static int siguienteMantenimiento = 1;

    public static void main(String[] args) {

    cargarDatosEjemplo();

    int opcion;

    // El ciclo do-while mantiene activo el menú principal.
    do {

        mostrarMenu();

        opcion = leerEntero("Seleccione una opción: ");

        switch (opcion) {

            case 1:
                registrarVehiculo();
                break;

            case 2:
                mostrarVehiculos();
                break;

            case 3:
                buscarVehiculo();
                break;

            case 4:
                actualizarKilometraje();
                break;

            case 5:
                cambiarEstadoVehiculo();
                break;

            case 6:
                registrarMantenimiento();
                break;

            case 7:
                mostrarMantenimientos();
                break;

            case 8:
                historialVehiculo();
                break;

            case 9:
                registrarCombustible();
                break;

            case 10:
                mostrarConsumo();
                break;

            case 11:
                mostrarAlertas();
                break;

            case 12:
                diagnosticoBasico();
                break;

            case 13:
                mostrarReportes();
                break;

            case 14:
                System.out.println(
                    "Gracias por utilizar el sistema."
                );
                break;

            default:
                System.out.println("Opción inválida.");
        }

        if (opcion != 14) {
            pausar();
        }

    } while (opcion != 14);

    entrada.close();
}
        

    public static void mostrarMenu() {
        System.out.println("\n==============================================");
        System.out.println("       SISTEMA DE MANTENIMIENTO VEHICULAR");
        System.out.println("==============================================");
        System.out.println("1. Registrar vehiculo");
        System.out.println("2. Mostrar vehiculos");
        System.out.println("3. Buscar vehiculo");
        System.out.println("4. Actualizar kilometraje");
        System.out.println("5. Cambiar estado del vehiculo");
        System.out.println("6. Registrar mantenimiento");
        System.out.println("7. Mostrar mantenimientos");
        System.out.println("8. Consultar historial del vehiculo");
        System.out.println("9. Registrar combustible");
        System.out.println("10. Mostrar consumo de combustible");
        System.out.println("11. Mostrar alertas de mantenimiento");
        System.out.println("12. Diagnostico basico");
        System.out.println("13. Mostrar reportes");
        System.out.println("14. Salir");
        System.out.println("==============================================");
    }

    public static void registrarVehiculo() {
        System.out.println("\n========== REGISTRAR VEHICULO ==========");

        String placa = leerTexto("Placa: ").toUpperCase();

        if (buscarIndiceVehiculo(placa) != -1) {
            System.out.println("Ya existe un vehiculo con esa placa.");
            return;
        }

        String marca = leerTexto("Marca: ");
        String modelo = leerTexto("Modelo: ");
        int anio = leerEnteroPositivo("Anio: ");
        int kilometraje = leerEnteroNoNegativo("Kilometraje actual: ");

        idVehiculos.add(siguienteVehiculo);
        placas.add(placa);
        marcas.add(marca);
        modelos.add(modelo);
        anios.add(anio);
        kilometrajes.add(kilometraje);
        estadosVehiculo.add("Disponible");

        siguienteVehiculo++;

        System.out.println("Vehiculo registrado correctamente.");
    }

    public static void mostrarVehiculos() {
        System.out.println("\n========== LISTA DE VEHICULOS ==========");

        if (placas.isEmpty()) {
            System.out.println("No hay vehiculos registrados.");
            return;
        }

        for (int i = 0; i < placas.size(); i++) {
            imprimirVehiculo(i);
        }
    }

    public static void imprimirVehiculo(int indice) {
        System.out.println("------------------------------------------");
        System.out.println("ID: " + idVehiculos.get(indice));
        System.out.println("Placa: " + placas.get(indice));
        System.out.println("Marca: " + marcas.get(indice));
        System.out.println("Modelo: " + modelos.get(indice));
        System.out.println("Anio: " + anios.get(indice));
        System.out.println("Kilometraje: " + kilometrajes.get(indice) + " km");
        System.out.println("Estado: " + estadosVehiculo.get(indice));
    }

    public static void buscarVehiculo() {
        System.out.println("\n========== BUSCAR VEHICULO ==========");

        String placa = leerTexto("Ingrese la placa: ").toUpperCase();
        int indice = buscarIndiceVehiculo(placa);

        if (indice == -1) {
            System.out.println("Vehiculo no encontrado.");
        } else {
            imprimirVehiculo(indice);
        }
    }

    public static int buscarIndiceVehiculo(String placa) {
        for (int i = 0; i < placas.size(); i++) {
            if (placas.get(i).equalsIgnoreCase(placa)) {
                return i;
            }
        }

        return -1;
    }

    public static void actualizarKilometraje() {
        System.out.println("\n========== ACTUALIZAR KILOMETRAJE ==========");

        String placa = leerTexto("Ingrese la placa: ").toUpperCase();
        int indice = buscarIndiceVehiculo(placa);

        if (indice == -1) {
            System.out.println("Vehiculo no encontrado.");
            return;
        }

        int nuevoKilometraje = leerEnteroNoNegativo("Nuevo kilometraje: ");

        if (nuevoKilometraje < kilometrajes.get(indice)) {
            System.out.println("El nuevo kilometraje no puede ser menor al anterior.");
        } else {
            kilometrajes.set(indice, nuevoKilometraje);
            System.out.println("Kilometraje actualizado.");
        }
    }

    public static void cambiarEstadoVehiculo() {
        System.out.println("\n========== CAMBIAR ESTADO ==========");

        String placa = leerTexto("Ingrese la placa: ").toUpperCase();
        int indice = buscarIndiceVehiculo(placa);

        if (indice == -1) {
            System.out.println("Vehiculo no encontrado.");
            return;
        }

        System.out.println("1. Disponible");
        System.out.println("2. En mantenimiento");
        System.out.println("3. Fuera de servicio");

        int opcion = leerEntero("Seleccione el nuevo estado: ");

        switch (opcion) {
            case 1:
                estadosVehiculo.set(indice, "Disponible");
                break;
            case 2:
                estadosVehiculo.set(indice, "En mantenimiento");
                break;
            case 3:
                estadosVehiculo.set(indice, "Fuera de servicio");
                break;
            default:
                System.out.println("Estado invalido.");
                return;
        }

        System.out.println("Estado actualizado correctamente.");
    }

    public static void registrarMantenimiento() {
        System.out.println("\n========== REGISTRAR MANTENIMIENTO ==========");

        String placa = leerTexto("Placa del vehiculo: ").toUpperCase();
        int indice = buscarIndiceVehiculo(placa);

        if (indice == -1) {
            System.out.println("Primero debe registrar el vehiculo.");
            return;
        }

        System.out.println("1. Preventivo");
        System.out.println("2. Correctivo");

        int opcionTipo = leerEntero("Tipo de mantenimiento: ");
        String tipo;

        if (opcionTipo == 1) {
            tipo = "Preventivo";
        } else if (opcionTipo == 2) {
            tipo = "Correctivo";
        } else {
            System.out.println("Tipo invalido.");
            return;
        }

        System.out.println("\nSeleccione el servicio:");
        System.out.println("1. Cambio de aceite");
        System.out.println("2. Frenos");
        System.out.println("3. Motor");
        System.out.println("4. Suspension");
        System.out.println("5. Sistema electrico");
        System.out.println("6. Llantas");
        System.out.println("7. Aire acondicionado");
        System.out.println("8. Mantenimiento general");
        System.out.println("9. Otro");

        int opcionServicio = leerEntero("Servicio: ");
        String servicio = obtenerServicio(opcionServicio);

        if (servicio.equals("Invalido")) {
            System.out.println("Servicio invalido.");
            return;
        }

        String descripcion = leerTexto("Descripcion: ");
        double costo = leerDoubleNoNegativo("Costo: ");
        int km = leerEnteroNoNegativo("Kilometraje del servicio: ");
        String fecha = leerTexto("Fecha (dd/mm/aaaa): ");

        idMantenimientos.add(siguienteMantenimiento);
        placaMantenimiento.add(placa);
        tiposMantenimiento.add(tipo);
        servicios.add(servicio);
        descripciones.add(descripcion);
        costos.add(costo);
        kilometrajeMantenimiento.add(km);
        fechas.add(fecha);

        siguienteMantenimiento++;

        estadosVehiculo.set(indice, "Disponible");

        System.out.println("Mantenimiento registrado correctamente.");
    }

    public static String obtenerServicio(int opcion) {
        switch (opcion) {
            case 1:
                return "Cambio de aceite";
            case 2:
                return "Frenos";
            case 3:
                return "Motor";
            case 4:
                return "Suspension";
            case 5:
                return "Sistema electrico";
            case 6:
                return "Llantas";
            case 7:
                return "Aire acondicionado";
            case 8:
                return "Mantenimiento general";
            case 9:
                return "Otro";
            default:
                return "Invalido";
        }
    }

    public static void mostrarMantenimientos() {
        System.out.println("\n========== LISTA DE MANTENIMIENTOS ==========");

        if (idMantenimientos.isEmpty()) {
            System.out.println("No hay mantenimientos registrados.");
            return;
        }

        for (int i = 0; i < idMantenimientos.size(); i++) {
            imprimirMantenimiento(i);
        }
    }

    public static void imprimirMantenimiento(int indice) {
        System.out.println("------------------------------------------");
        System.out.println("ID: " + idMantenimientos.get(indice));
        System.out.println("Placa: " + placaMantenimiento.get(indice));
        System.out.println("Tipo: " + tiposMantenimiento.get(indice));
        System.out.println("Servicio: " + servicios.get(indice));
        System.out.println("Descripcion: " + descripciones.get(indice));
        System.out.println("Costo: L " + costos.get(indice));
        System.out.println("Kilometraje: " + kilometrajeMantenimiento.get(indice));
        System.out.println("Fecha: " + fechas.get(indice));
    }

    public static void historialVehiculo() {
        System.out.println("\n========== HISTORIAL DEL VEHICULO ==========");

        String placa = leerTexto("Ingrese la placa: ").toUpperCase();
        int indiceVehiculo = buscarIndiceVehiculo(placa);

        if (indiceVehiculo == -1) {
            System.out.println("Vehiculo no encontrado.");
            return;
        }

        imprimirVehiculo(indiceVehiculo);

        double total = 0;
        boolean encontrado = false;

        System.out.println("\nMANTENIMIENTOS REALIZADOS:");

        for (int i = 0; i < placaMantenimiento.size(); i++) {
            if (placaMantenimiento.get(i).equalsIgnoreCase(placa)) {
                imprimirMantenimiento(i);
                total += costos.get(i);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No existen mantenimientos para este vehiculo.");
        }

        System.out.println("Total gastado: L " + total);
    }

    public static void registrarCombustible() {
        System.out.println("\n========== REGISTRAR COMBUSTIBLE ==========");

        String placa = leerTexto("Placa del vehiculo: ").toUpperCase();

        if (buscarIndiceVehiculo(placa) == -1) {
            System.out.println("Vehiculo no encontrado.");
            return;
        }

        int anterior = leerEnteroNoNegativo("Kilometraje anterior: ");
        int actual = leerEnteroNoNegativo("Kilometraje actual: ");

        if (actual <= anterior) {
            System.out.println("El kilometraje actual debe ser mayor.");
            return;
        }

        double cantidadLitros = leerDoublePositivo("Litros utilizados: ");
        double costo = leerDoubleNoNegativo("Costo del combustible: ");

        placaCombustible.add(placa);
        kmAnterior.add(anterior);
        kmActual.add(actual);
        litros.add(cantidadLitros);
        costoCombustible.add(costo);

        System.out.println("Registro de combustible guardado.");
    }

    public static void mostrarConsumo() {
        System.out.println("\n========== CONSUMO DE COMBUSTIBLE ==========");

        if (placaCombustible.isEmpty()) {
            System.out.println("No hay registros de combustible.");
            return;
        }

        for (int i = 0; i < placaCombustible.size(); i++) {
            double distancia = kmActual.get(i) - kmAnterior.get(i);
            double consumo = distancia / litros.get(i);

            System.out.println("------------------------------------------");
            System.out.println("Placa: " + placaCombustible.get(i));
            System.out.println("Distancia: " + distancia + " km");
            System.out.println("Litros: " + litros.get(i));
            System.out.println("Costo: L " + costoCombustible.get(i));
            System.out.printf("Rendimiento: %.2f km/L%n", consumo);
            System.out.println("Evaluacion: " + evaluarConsumo(consumo));
        }
    }

    public static String evaluarConsumo(double consumo) {
        if (consumo >= 12) {
            return "Excelente";
        } else if (consumo >= 10) {
            return "Bueno";
        } else if (consumo >= 8) {
            return "Regular";
        } else {
            return "Alto consumo";
        }
    }

    public static void mostrarAlertas() {
        System.out.println("\n========== ALERTAS DE MANTENIMIENTO ==========");

        if (placas.isEmpty()) {
            System.out.println("No hay vehiculos registrados.");
            return;
        }

        for (int i = 0; i < placas.size(); i++) {
            int kmUltimoServicio = obtenerUltimoKilometraje(placas.get(i));
            int kmActualVehiculo = kilometrajes.get(i);
            int recorrido = kmActualVehiculo - kmUltimoServicio;

            System.out.println("------------------------------------------");
            System.out.println("Vehiculo: " + marcas.get(i) + " " + modelos.get(i));
            System.out.println("Placa: " + placas.get(i));
            System.out.println("Kilometraje actual: " + kmActualVehiculo);
            System.out.println("Ultimo servicio registrado: " + kmUltimoServicio);

            if (recorrido >= 5000) {
                System.out.println("ALERTA: Mantenimiento vencido.");
            } else if (recorrido >= 4000) {
                System.out.println("AVISO: Mantenimiento proximo.");
            } else {
                System.out.println("Estado: Mantenimiento en condiciones normales.");
            }
        }
    }

    public static int obtenerUltimoKilometraje(String placa) {
        int ultimo = 0;

        for (int i = 0; i < placaMantenimiento.size(); i++) {
            if (placaMantenimiento.get(i).equalsIgnoreCase(placa)) {
                if (kilometrajeMantenimiento.get(i) > ultimo) {
                    ultimo = kilometrajeMantenimiento.get(i);
                }
            }
        }

        return ultimo;
    }

    public static void diagnosticoBasico() {
        System.out.println("\n========== DIAGNOSTICO BASICO ==========");
        System.out.println("1. El vehiculo no enciende");
        System.out.println("2. El motor se sobrecalienta");
        System.out.println("3. Hay vibraciones");
        System.out.println("4. Se escucha un ruido extrano");
        System.out.println("5. Consume demasiado combustible");
        System.out.println("6. Presenta problemas al frenar");

        int opcion = leerEntero("Seleccione el sintoma: ");

        switch (opcion) {
            case 1:
                System.out.println("Posibles causas: bateria, arranque o sistema electrico.");
                break;
            case 2:
                System.out.println("Posibles causas: refrigerante, radiador o termostato.");
                break;
            case 3:
                System.out.println("Posibles causas: llantas, suspension o alineacion.");
                break;
            case 4:
                System.out.println("Posibles causas: motor, suspension o piezas sueltas.");
                break;
            case 5:
                System.out.println("Posibles causas: filtros, sensores o problemas de inyeccion.");
                break;
            case 6:
                System.out.println("Posibles causas: pastillas, discos o liquido de frenos.");
                break;
            default:
                System.out.println("Opcion invalida.");
        }

        System.out.println("Recomendacion: realizar una revision con un tecnico calificado.");
    }

    public static void mostrarReportes() {
        System.out.println("\n========== REPORTES GENERALES ==========");

        int disponibles = 0;
        int mantenimiento = 0;
        int fueraServicio = 0;

        for (int i = 0; i < estadosVehiculo.size(); i++) {
            String estado = estadosVehiculo.get(i);

            if (estado.equals("Disponible")) {
                disponibles++;
            } else if (estado.equals("En mantenimiento")) {
                mantenimiento++;
            } else if (estado.equals("Fuera de servicio")) {
                fueraServicio++;
            }
        }

        int preventivos = 0;
        int correctivos = 0;
        double totalMantenimiento = 0;

        for (int i = 0; i < tiposMantenimiento.size(); i++) {
            if (tiposMantenimiento.get(i).equals("Preventivo")) {
                preventivos++;
            } else if (tiposMantenimiento.get(i).equals("Correctivo")) {
                correctivos++;
            }

            totalMantenimiento += costos.get(i);
        }

        double totalCombustible = 0;

        for (int i = 0; i < costoCombustible.size(); i++) {
            totalCombustible += costoCombustible.get(i);
        }

        System.out.println("Vehiculos registrados: " + placas.size());
        System.out.println("Disponibles: " + disponibles);
        System.out.println("En mantenimiento: " + mantenimiento);
        System.out.println("Fuera de servicio: " + fueraServicio);
        System.out.println("Mantenimientos registrados: " + idMantenimientos.size());
        System.out.println("Preventivos: " + preventivos);
        System.out.println("Correctivos: " + correctivos);
        System.out.println("Gasto en mantenimiento: L " + totalMantenimiento);
        System.out.println("Gasto en combustible: L " + totalCombustible);
    }

    public static String leerTexto(String mensaje) {
        String texto;

        do {
            System.out.print(mensaje);
            texto = entrada.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("El dato no puede estar vacio.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException error) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }

    public static int leerEnteroPositivo(String mensaje) {
        int numero;

        do {
            numero = leerEntero(mensaje);

            if (numero <= 0) {
                System.out.println("El numero debe ser mayor que cero.");
            }
        } while (numero <= 0);

        return numero;
    }

    public static int leerEnteroNoNegativo(String mensaje) {
        int numero;

        do {
            numero = leerEntero(mensaje);

            if (numero < 0) {
                System.out.println("El numero no puede ser negativo.");
            }
        } while (numero < 0);

        return numero;
    }

    public static double leerDoubleNoNegativo(String mensaje) {
        double numero;

        do {
            try {
                System.out.print(mensaje);
                numero = Double.parseDouble(entrada.nextLine());

                if (numero < 0) {
                    System.out.println("El numero no puede ser negativo.");
                }
            } catch (NumberFormatException error) {
                System.out.println("Debe ingresar un numero valido.");
                numero = -1;
            }
        } while (numero < 0);

        return numero;
    }

    public static double leerDoublePositivo(String mensaje) {
        double numero;

        do {
            numero = leerDoubleNoNegativo(mensaje);

            if (numero <= 0) {
                System.out.println("El numero debe ser mayor que cero.");
            }
        } while (numero <= 0);

        return numero;
    }

    public static void pausar() {
        System.out.println("\nPresione ENTER para continuar...");
        entrada.nextLine();
    }

    public static void cargarDatosEjemplo() {
        idVehiculos.add(siguienteVehiculo);
        placas.add("HAA-1234");
        marcas.add("Toyota");
        modelos.add("Hilux");
        anios.add(2022);
        kilometrajes.add(85400);
        estadosVehiculo.add("Disponible");
        siguienteVehiculo++;

        idVehiculos.add(siguienteVehiculo);
        placas.add("HBB-5678");
        marcas.add("Nissan");
        modelos.add("Frontier");
        anios.add(2021);
        kilometrajes.add(73200);
        estadosVehiculo.add("Disponible");
        siguienteVehiculo++;

        idMantenimientos.add(siguienteMantenimiento);
        placaMantenimiento.add("HAA-1234");
        tiposMantenimiento.add("Preventivo");
        servicios.add("Cambio de aceite");
        descripciones.add("Cambio de aceite y filtro");
        costos.add(1500.0);
        kilometrajeMantenimiento.add(80000);
        fechas.add("10/08/2026");
        siguienteMantenimiento++;

        placaCombustible.add("HAA-1234");
        kmAnterior.add(84000);
        kmActual.add(84500);
        litros.add(45.0);
        costoCombustible.add(4200.0);

    }
    
}
