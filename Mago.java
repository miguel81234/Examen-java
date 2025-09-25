public class Mago extends Personaje {
    public Mago(String nombre, String tipo, String secreto) {
        super(nombre, tipo, secreto);
    }

    @Override
    public void accion() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Tipo: " + getTipo());
        System.out.println(getNombre() + " lanza un hechizo de fuego ");
    }
}
