package abstract_factory;

public class AdminFactory implements AbstractFactory{
    @Override
    public InterfazUI crearUI() {
        return new AdminUI();
    }
    @Override
    public MetodoEnvio crearEnvio() {
        return new EnvioExpress(); // El Admin tiene envío Express
    }

}
