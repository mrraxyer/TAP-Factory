/**
 * Interfaz que define las acciones comunes para cualquier tipo de vehículo.
 */
interface Vehiculo {

    /**
     * Aumenta la velocidad del vehículo.
     */
    void acelerar();

    /**
     * Aplica los frenos para detener o reducir la velocidad del vehículo.
     */
    void frenar();

    /**
     * Imprime los detalles del vehículo en la salida estándar.
     */
    void mostrarInfo();
}

/**
 * Implementación concreta de Vehiculo que representa un Coche.
 */
class Coche implements Vehiculo {
    private String marca;
    private String modelo;

    /**
     * Constructor para la clase Coche.
     *
     * @param marca La marca del coche.
     * @param modelo El modelo específico del coche.
     */
    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public void acelerar() {
        System.out.println("El coche " + marca + " " + modelo + " está acelerando por la carretera");
    }

    @Override
    public void frenar() {
        System.out.println("El coche está frenando con frenos de disco");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Coche: " + marca + " " + modelo + " - 4 ruedas, motor a gasolina");
    }
}

/**
 * Implementación concreta de Vehiculo que representa una Motocicleta.
 */
class Motocicleta implements Vehiculo {
    private String marca;
    private int cilindrada;

    /**
     * Constructor para la clase Motocicleta.
     *
     * @param marca La marca de la motocicleta.
     * @param cilindrada El desplazamiento del motor en centímetros cúbicos.
     */
    public Motocicleta(String marca, int cilindrada) {
        this.marca = marca;
        this.cilindrada = cilindrada;
    }

    @Override
    public void acelerar() {
        System.out.println("La motocicleta " + marca + " está acelerando con " + cilindrada + "cc");
    }

    @Override
    public void frenar() {
        System.out.println("La motocicleta está frenando con precaución");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Motocicleta: " + marca + " " + cilindrada + "cc - 2 ruedas, ágil y rápida");
    }
}

/**
 * Implementación concreta de Vehiculo que representa un Camión.
 */
class Camion implements Vehiculo {
    private String marca;
    private double capacidadCarga;

    /**
     * Constructor para la clase Camion.
     *
     * @param marca La marca del camión.
     * @param capacidadCarga La capacidad de carga en toneladas.
     */
    public Camion(String marca, double capacidadCarga) {
        this.marca = marca;
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void acelerar() {
        System.out.println("El camión " + marca + " está acelerando lentamente con " + capacidadCarga + " toneladas");
    }

    @Override
    public void frenar() {
        System.out.println("El camión está frenando con sistema de frenos neumático");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Camión: " + marca + " - Capacidad: " + capacidadCarga + " toneladas");
    }
}

/**
 * Enumeración que representa los tipos de vehículos soportados en la fábrica.
 */
enum TipoVehiculo {
    COCHE, MOTOCICLETA, CAMION
}

/**
 * Clase Factory responsable de crear instancias de Vehiculo.
 * Encapsula la lógica de creación de objetos basada en el tipo de entrada.
 */
class VehiculoFactory {

    /**
     * Crea una instancia de vehículo específica basada en el tipo y parámetros proporcionados.
     *
     * @param tipo El tipo de vehículo a instanciar.
     * @param parametros Argumentos variables para la configuración del vehículo (ej. marca, modelo/specs).
     * @return Un objeto concreto que implementa la interfaz Vehiculo.
     * @throws IllegalArgumentException Si el tipo de vehículo proporcionado no es soportado.
     */
    public static Vehiculo crearVehiculo(TipoVehiculo tipo, String... parametros) {
        switch (tipo) {
            case COCHE:
                if (parametros.length >= 2) {
                    return new Coche(parametros[0], parametros[1]);
                } else {
                    return new Coche("Toyota", "Corolla");
                }

            case MOTOCICLETA:
                if (parametros.length >= 2) {
                    try {
                        int cilindrada = Integer.parseInt(parametros[1]);
                        return new Motocicleta(parametros[0], cilindrada);
                    } catch (NumberFormatException e) {
                        return new Motocicleta(parametros[0], 250);
                    }
                } else {
                    return new Motocicleta("Yamaha", 250);
                }

            case CAMION:
                if (parametros.length >= 2) {
                    try {
                        double capacidad = Double.parseDouble(parametros[1]);
                        return new Camion(parametros[0], capacidad);
                    } catch (NumberFormatException e) {
                        return new Camion(parametros[0], 10.0);
                    }
                } else {
                    return new Camion("Volvo", 15.0);
                }

            default:
                throw new IllegalArgumentException("Tipo de vehículo no soportado: " + tipo);
        }
    }

    /**
     * Método auxiliar para crear un vehículo por defecto de un tipo específico.
     *
     * @param tipo El tipo de vehículo requerido.
     * @return Una instancia por defecto del tipo de vehículo especificado.
     */
    public static Vehiculo crearVehiculoPorDefecto(TipoVehiculo tipo) {
        return crearVehiculo(tipo);
    }
}

/**
 * Clase principal para demostrar la funcionalidad del Patrón Factory.
 */
public class FactoryPatternDemo {

    /**
     * Método de ejecución principal.
     * Demuestra la creación estática y dinámica de vehículos y el comportamiento polimórfico.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN FACTORY ===\n");

        Vehiculo coche1 = VehiculoFactory.crearVehiculo(TipoVehiculo.COCHE, "Honda", "Civic");
        Vehiculo moto1 = VehiculoFactory.crearVehiculo(TipoVehiculo.MOTOCICLETA, "Kawasaki", "600");
        Vehiculo camion1 = VehiculoFactory.crearVehiculo(TipoVehiculo.CAMION, "Mercedes", "12.5");

        Vehiculo coche2 = VehiculoFactory.crearVehiculoPorDefecto(TipoVehiculo.COCHE);
        Vehiculo moto2 = VehiculoFactory.crearVehiculoPorDefecto(TipoVehiculo.MOTOCICLETA);

        Vehiculo[] vehiculos = {coche1, moto1, camion1, coche2, moto2};

        System.out.println("1. INFORMACIÓN DE VEHÍCULOS:");
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.mostrarInfo();
        }

        System.out.println("\n2. ACELERANDO TODOS LOS VEHÍCULOS:");
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.acelerar();
        }

        System.out.println("\n3. FRENANDO TODOS LOS VEHÍCULOS:");
        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.frenar();
        }

        System.out.println("\n4. CREACIÓN DINÁMICA BASADA EN INPUT:");

        String[] tiposInput = {"COCHE", "MOTOCICLETA", "CAMION"};

        for (String tipoStr : tiposInput) {
            try {
                TipoVehiculo tipo = TipoVehiculo.valueOf(tipoStr);
                Vehiculo vehiculo = VehiculoFactory.crearVehiculoPorDefecto(tipo);
                System.out.print("Creado dinámicamente: ");
                vehiculo.mostrarInfo();
            } catch (IllegalArgumentException e) {
                System.out.println("Tipo de vehículo no válido: " + tipoStr);
            }
        }

        System.out.println("\n=== FIN DE LA DEMOSTRACIÓN ===");
    }
}

/**
 * Implementación concreta adicional para una Bicicleta.
 * Incluida para demostrar la extensibilidad del patrón.
 */
class Bicicleta implements Vehiculo {
    private String tipo;
    private int numVelocidades;

    /**
     * Constructor para la clase Bicicleta.
     *
     * @param tipo El tipo de bicicleta (ej. Montaña, Ruta).
     * @param numVelocidades El número de velocidades disponibles.
     */
    public Bicicleta(String tipo, int numVelocidades) {
        this.tipo = tipo;
        this.numVelocidades = numVelocidades;
    }

    @Override
    public void acelerar() {
        System.out.println("La bicicleta " + tipo + " está siendo pedaleada");
    }

    @Override
    public void frenar() {
        System.out.println("La bicicleta está frenando con frenos de mano");
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Bicicleta: " + tipo + " - " + numVelocidades + " velocidades, ecológica");
    }
}