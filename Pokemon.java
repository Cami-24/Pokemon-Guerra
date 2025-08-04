public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private String nombreHabilidad;
    private String tipoEfecto;
    private int valorEfecto;
    private int probabilidad;
    private boolean yaUsado;

    //Constructor
    public Pokemon(String nombre, String tipo, int ataque, int defensa, String nombreHabilidad, String tipoEfecto, int valorEfecto, int probabilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.nombreHabilidad = nombreHabilidad;
        this.tipoEfecto = tipoEfecto;
        this.valorEfecto = valorEfecto;
        this.probabilidad = probabilidad;
        this.yaUsado = false;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public String getNombreHabilidad() {
        return nombreHabilidad;
    }

    public void setNombreHabilidad(String nombreHabilidad) {
        this.nombreHabilidad = nombreHabilidad;
    }

    public String getTipoEfecto() {
        return tipoEfecto;
    }

    public void setTipoEfecto(String tipoEfecto) {
        this.tipoEfecto = tipoEfecto;
    }

    public int getValorEfecto() {
        return valorEfecto;
    }

    public void setValorEfecto(int valorEfecto) {
        this.valorEfecto = valorEfecto;
    }

    public int getProbabilidad() {
        return probabilidad;
    }

    public void setProbabilidad(int probabilidad) {
        this.probabilidad = probabilidad;
    }

    public boolean isYaUsado() {
        return yaUsado;
    }

    public void setYaUsado(boolean yaUsado) {
        this.yaUsado = yaUsado;
    }

    //Métodos
    public boolean activarHabilidad() {
        int random = (int)(Math.random() * 101); // Número entre 0 y 100
        return random <= probabilidad;
    }

    public void marcarComoUsado() {
    this.yaUsado = true;
    }

}