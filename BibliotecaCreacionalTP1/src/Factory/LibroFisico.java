package Factory;

public class LibroFisico implements Libro {

    @Override
    public void mostrarTipo() {
        System.out.println("El libro es físico.");
    }

    @Override
    public String toString() {
        return "LibroFisico{}";
    }
}
