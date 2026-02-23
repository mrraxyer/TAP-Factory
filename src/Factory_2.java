/**
 * Interfaz que define el contrato para las fábricas de creación de automóviles.
 * Las fábricas específicas implementarán esto para crear tipos de coches concretos.
 */
interface CarFactory {

    /**
     * Crea una nueva instancia de un coche.
     *
     * @return Una implementación concreta de la interfaz Car.
     */
    Car createCar();
}

/**
 * Interfaz que define el comportamiento estándar para todos los tipos de coches.
 */
interface Car {

    /**
     * Ejecuta el proceso de ensamblaje del vehículo.
     */
    void assemble();
}

/**
 * Implementación concreta de Car que representa un modelo Sedán.
 */
class Sedan implements Car {

    @Override
    public void assemble() {
        System.out.println("Assembling a sedan car.");
    }
}

/**
 * Implementación concreta de Car que representa un modelo SUV.
 */
class SUV implements Car {

    @Override
    public void assemble() {
        System.out.println("Assembling an SUV car.");
    }
}

/**
 * Fábrica concreta dedicada a la creación de instancias de Sedán.
 */
class SedanFactory implements CarFactory {

    @Override
    public Car createCar() {
        return new Sedan();
    }
}

/**
 * Fábrica concreta dedicada a la creación de instancias de SUV.
 */
class SUVFactory implements CarFactory {

    @Override
    public Car createCar() {
        return new SUV();
    }
}

/**
 * Punto de entrada principal para la demostración del Patrón Factory.
 * Esta clase actúa como el cliente que consume las fábricas.
 */
public class Main {

    /**
     * Método principal para ejecutar la aplicación.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        CarFactory sedanFactory = new SedanFactory();
        Car sedan = sedanFactory.createCar();
        sedan.assemble();

        CarFactory suvFactory = new SUVFactory();
        Car suv = suvFactory.createCar();
        suv.assemble();
    }
}