public class Guerrero extends Personaje {
    public Guerrero(String nombre, String tipo, String secreto) {
        super(nombre, tipo, secreto);
    }

    @Override
    public void accion() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Tipo: " + getTipo());
        System.out.println(getNombre() + " ataca con su espada ");
    }
}
