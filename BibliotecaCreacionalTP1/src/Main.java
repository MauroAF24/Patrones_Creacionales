import singleton.Database;
import Factory.*;
import abstract_factory.*;
import Builder.*;
import prototype.*;

public class Main {
    public static void main(String[] args) {
        //SINGLETON
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("                            Singleton                           ");
        System.out.println("-------------------------------------------------------------------------");


        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();


        db1.agregarLibro("El principito");
        db2.agregarLibro("Harry Potter");
        db1.agregarLibro("El fantasma de Canterville");

        //Listamos usando ahora el db2
        System.out.println("Los libros que se encuentran en la segunda database son: " + db2.getLibros());


        //Verificamos el Singleton

        System.out.println("¿La database1 y la database2 tienen el mismo código/instancia? " + (db1 == db2));

        //Gracias al Lombok vamos a poder imprimir con el metodo @ToString

        System.out.println(db1);

        //Ahora vamos a probar los metodos equals() y el hashCode()

        System.out.println("¿La database 1 es igual a la database 2? " + db1.equals(db2));
        System.out.println("El código de la database 1 es: " + db1.hashCode());
        System.out.println("El código de la database 2 es: " + db2.hashCode());

        //Factory Method
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("                            Factory Method                           ");
        System.out.println("-------------------------------------------------------------------------");

// Instanciamos la clase abstracta
        LogisticaLibro logistica = new LogisticaLibro() {
            @Override
            public Libro crearLibro() {
                return null;
            }
        };

        // Crear un libro físico
        Libro libroFisico = logistica.crearLibro("FISICO");
        libroFisico.mostrarTipo();

        // Crear un libro digital
        Libro libroDigital = logistica.crearLibro("DIGITAL");
        libroDigital.mostrarTipo();

        //Creamos un tipo que no sea soportado | Esta comentado porque no se encuentra el tipo. Y se interrumpe el programa
        //Libro libro = logistica.crearLibro("");

        System.out.println("-------------------------------------------------------------------------");
        System.out.println("                            Abstract Factory                           ");
        System.out.println("-------------------------------------------------------------------------");
        //AbstractFactory

        AbstractFactory adminFactory = new AdminFactory();
        AbstractFactory usuarioFactory = new UsuarioFactory();

        // Admin
        InterfazUI adminUI = adminFactory.crearUI();
        MetodoEnvio adminEnvio = adminFactory.crearEnvio();

        adminUI.mostrar();
        adminEnvio.enviar();

        System.out.println("________________________________");

        // Usuario
        InterfazUI usuarioUI = usuarioFactory.crearUI();
        MetodoEnvio usuarioEnvio = usuarioFactory.crearEnvio();

        usuarioUI.mostrar();
        usuarioEnvio.enviar();




        System.out.println("-------------------------------------------------------------------------");
        System.out.println("                            Builder                           ");
        System.out.println("-------------------------------------------------------------------------");
        //Builder

        Usuario usuario1 = new Usuario.Builder()
                .nombreDeUsuario("Juani")
                .email("juani@gmail.com")
                .edad(25)
                .build();

        Usuario usuario2 = new Usuario.Builder()
                .nombreDeUsuario("Agustín")
                .email("Agus1721@gmail.com")
                .edad(22)
                .build();

        System.out.print(usuario1);
        System.out.println("");
        System.out.println(usuario2);

        System.out.println("-------------------------------------------------------------------------");
        System.out.println("                            Prototype                           ");
        System.out.println("-------------------------------------------------------------------------");
        //Prototype

        // Crear préstamo original
        Prestamo prestamoOriginal = new Prestamo(
                "El Señor de los Anillos",
                "Juani",
                "02/09/2025",
                "10/12/2025"
        );

        System.out.println("Préstamo original:");
        System.out.println(prestamoOriginal);

        // Clonar el préstamo
        Prestamo prestamoClonado = prestamoOriginal.clone();

        System.out.println("\nPréstamo clonado:");
        System.out.println(prestamoClonado);

        // Modificar el libro en el préstamo clonado
        prestamoClonado.setLibro("Harry Potter y la Piedra Filosofal");
        prestamoClonado.setUsuario("Hernesto");
        prestamoClonado.setFechaFin("21/10/25");

        System.out.println("\nDespués de modificar el libro del préstamo clonado:");
        System.out.println("Préstamo original: " + prestamoOriginal);
        System.out.println("Préstamo clonado: " + prestamoClonado);

    }
}
