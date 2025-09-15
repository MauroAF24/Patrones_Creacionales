package abstract_factory;

class EnvioExpress implements MetodoEnvio {
    @Override
    public void enviar(){
        System.out.println("Envio express en curso");
    }

    @Override
    public String toString() {
        return "EnvioExpress{}";
    }
}
