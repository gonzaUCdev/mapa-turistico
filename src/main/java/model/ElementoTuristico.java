package model;

/**
 * Entidad del problema: puede ser el país, una región, una ciudad,
 * una categoría turística o un lugar turístico concreto.
 * El código es el identificador único y no cambia; el nombre sí.
 */
public class ElementoTuristico {

    private final String codigo;
    private String nombre;
    private final TipoElemento tipo;

    public ElementoTuristico(String codigo, String nombre, TipoElemento tipo) {
        this.codigo = codigo.toUpperCase();
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getCodigo() { return codigo; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public TipoElemento getTipo() { return tipo; }

    public boolean esLugar() { return tipo == TipoElemento.LUGAR; }

    @Override
    public String toString() {
        return nombre + " [" + codigo + "]";
    }
}
