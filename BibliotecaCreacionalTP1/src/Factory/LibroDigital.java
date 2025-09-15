package Factory;

public class LibroDigital implements Libro {

    @Override
    public void mostrarTipo() {
        System.out.println("El libro es digital");
    }

    @Override
    public String toString() {
        return "LibroDigital{}";
    }
}

