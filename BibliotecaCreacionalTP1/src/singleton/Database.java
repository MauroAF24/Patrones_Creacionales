package singleton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Database {
    // Instancia única (Singleton)
    private static volatile Database instance;

    // Lista de libros
    private final List<String> libros;

    // Constructor privado
    private Database() {
        this.libros = new ArrayList<>();
    }

    // Método Singleton (doble verificación)
    public static Database getInstance() {
        if (instance == null) {
            synchronized (Database.class) {
                if (instance == null) {
                    instance = new Database();
                }
            }
        }
        return instance;
    }

    // ======= GETTER =======
    public List<String> getLibros() {
        return libros;
    }

    // ======= MÉTODOS =======
    public void agregarLibro(String libro) {
        libros.add(libro);
    }

    public List<String> listarLibros() {
        return Collections.unmodifiableList(libros);
    }

    // ======= toString =======
    @Override
    public String toString() {
        return "Database{" +
                "libros=" + libros +
                '}';
    }

    // ======= equals =======
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Database database = (Database) o;
        return Objects.equals(libros, database.libros);
    }

    // ======= hashCode =======
    @Override
    public int hashCode() {
        return Objects.hash(libros);
    }
}



