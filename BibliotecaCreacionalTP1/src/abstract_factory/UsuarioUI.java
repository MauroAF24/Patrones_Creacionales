package abstract_factory;
import lombok.Data;
@Data

class UsuarioUI implements InterfazUI {
    @Override
    public void mostrar(){
        System.out.println("Mostrando interfaz de Usuario");
    }

    @Override
    public String toString() {
        return "UsuarioUI{}";
    }

}
