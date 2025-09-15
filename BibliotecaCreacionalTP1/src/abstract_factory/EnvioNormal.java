package abstract_factory;

class EnvioNormal implements MetodoEnvio {
    @Override
    public void enviar(){
        System.out.println("Envio normal en curso");
    }

    @Override
    public String toString() {
        return "EnvioNormal{}";
    }

}
