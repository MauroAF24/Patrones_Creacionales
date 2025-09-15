package Builder;

public class Usuario {
    private String nombreDeUsuario;
    private String email;
    private int edad;

    // ===== Constructor privado =====
    private Usuario(Builder builder) {
        this.nombreDeUsuario = builder.nombreDeUsuario;
        this.email = builder.email;
        this.edad = builder.edad;
    }

    // ===== Getters =====
    public String getNombreDeUsuario() {
        return nombreDeUsuario;
    }

    public String getEmail() {
        return email;
    }

    public int getEdad() {
        return edad;
    }

    // ===== toString =====
    @Override
    public String toString() {
        return "Usuario{" +
                "nombreDeUsuario='" + nombreDeUsuario + '\'' +
                ", email='" + email + '\'' +
                ", edad=" + edad +
                '}';
    }

    // ===== Clase Builder interna =====
    public static class Builder {
        private String nombreDeUsuario;
        private String email;
        private int edad;

        public Builder nombreDeUsuario(String nombreDeUsuario) {
            this.nombreDeUsuario = nombreDeUsuario;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder edad(int edad) {
            this.edad = edad;
            return this;
        }

        public Usuario build() {
            return new Usuario(this);
        }
    }
}


