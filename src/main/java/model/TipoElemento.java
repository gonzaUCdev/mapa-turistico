package model;

/**
 * Niveles de la jerarquía del mapa turístico.
 * Cada tipo sabe qué tipo de elemento puede ir debajo de él.
 */
public enum TipoElemento {
    PAIS,
    REGION,
    CIUDAD,
    CATEGORIA,
    LUGAR;

    /** Tipo que debe tener un hijo de este elemento (null si es hoja). */
    public TipoElemento tipoHijo() {
        return switch (this) {
            case PAIS -> REGION;
            case REGION -> CIUDAD;
            case CIUDAD -> CATEGORIA;
            case CATEGORIA -> LUGAR;
            case LUGAR -> null;
        };
    }
}
