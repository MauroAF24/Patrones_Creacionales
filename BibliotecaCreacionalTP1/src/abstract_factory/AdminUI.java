package abstract_factory;

class AdminUI implements InterfazUI {

    @Override
    public void mostrar() {
    System.out.println("Mostrando interfaz de Administrador");
    }

    @Override
    public String toString() {
        return "AdminUI{}";
    }
}
