package Factory;

public abstract class LogisticaLibro {

    // Factory Method
    public abstract Libro crearLibro();

    // Lógica para crear el libro según el tipo
    public Libro crearLibro(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de libro no puede ser nulo o vacío");
        }
        switch (tipo.toUpperCase()) {
            case "FISICO":
                return new LibroFisico();

            case "DIGITAL":
                return new LibroDigital();

            default:
                throw new IllegalArgumentException("Tipo de libro desconocido: " + tipo);
        }
    }
}
