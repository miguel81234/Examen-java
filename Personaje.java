public abstract class Personaje {
    private String nombre;
    private String tipo;
    private String secreto;

    public Personaje(String nombre, String tipo, String secreto) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.secreto = secreto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    protected String getSecreto() {
        return secreto;
    }

    public void revelarSecreto() {
        System.out.println(nombre + " revela su secreto: " + secreto);
    }

    public abstract void accion();
}
