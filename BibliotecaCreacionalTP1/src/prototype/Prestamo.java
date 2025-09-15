package prototype;

public class Prestamo implements Cloneable {
    private String libro;
    private String usuario;
    private String fechaInicio;
    private String fechaFin;

    // Constructor
    public Prestamo(String libro, String usuario, String fechaInicio, String fechaFin) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    // ======= GETTERS =======
    public String getLibro() {
        return libro;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    // ======= SETTERS =======
    public void setLibro(String libro) {
        if (libro == null || libro.trim().isEmpty()) {
            this.libro = "Sin libro";
        } else {
            this.libro = libro;
        }
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    // ======= MÉTODO CLONE (Shallow Copy) =======
    @Override
    public Prestamo clone() {
        try {
            return (Prestamo) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Error al clonar el préstamo", e);
        }
    }

    // ======= toString =======
    @Override
    public String toString() {
        return "Préstamo{" +
                "Libro='" + libro + '\'' +
                ", Usuario='" + usuario + '\'' +
                ", FechaInicio='" + fechaInicio + '\'' +
                ", FechaFin='" + fechaFin + '\'' +
                '}';
    }
}

