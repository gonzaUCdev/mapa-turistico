package service;

/**
 * Carga los datos de prueba: 38 elementos en el árbol (5 niveles, altura 4)
 * y 18 lugares con 24 rutas en el grafo.
 */
public final class DatosIniciales {

    private DatosIniciales() { }

    public static MapaTuristico crearMapa() {
        MapaTuristico mapa = new MapaTuristico("COL", "Colombia");
        cargarJerarquia(mapa);
        cargarRutas(mapa);
        return mapa;
    }

    private static void cargarJerarquia(MapaTuristico m) {
        // Regiones
        m.registrar("COL", "CAR", "Región Caribe");
        m.registrar("COL", "AND", "Región Andina");
        m.registrar("COL", "INS", "Región Insular");
        // Ciudades
        m.registrar("CAR", "CTG", "Cartagena");
        m.registrar("CAR", "SMR", "Santa Marta");
        m.registrar("CAR", "BAQ", "Barranquilla");
        m.registrar("AND", "BOG", "Bogotá");
        m.registrar("AND", "MDE", "Medellín");
        m.registrar("INS", "ADZ", "San Andrés");
        // Categorías por ciudad
        m.registrar("CTG", "CTG-HIS", "Historia");
        m.registrar("CTG", "CTG-PLA", "Playas");
        m.registrar("SMR", "SMR-NAT", "Naturaleza");
        m.registrar("SMR", "SMR-HIS", "Historia");
        m.registrar("BAQ", "BAQ-CUL", "Cultura");
        m.registrar("BOG", "BOG-MUS", "Museos");
        m.registrar("BOG", "BOG-NAT", "Naturaleza");
        m.registrar("MDE", "MDE-CUL", "Cultura");
        m.registrar("MDE", "MDE-NAT", "Naturaleza");
        m.registrar("ADZ", "ADZ-PLA", "Playas");
        // Lugares turísticos (hojas del árbol y vértices del grafo)
        m.registrar("CTG-HIS", "CAM", "Ciudad Amurallada");
        m.registrar("CTG-HIS", "CSF", "Castillo San Felipe");
        m.registrar("CTG-PLA", "PBL", "Playa Blanca");
        m.registrar("CTG-PLA", "ROS", "Islas del Rosario");
        m.registrar("SMR-NAT", "TAY", "Parque Tayrona");
        m.registrar("SMR-NAT", "MIN", "Minca");
        m.registrar("SMR-HIS", "QSP", "Quinta de San Pedro Alejandrino");
        m.registrar("BAQ-CUL", "MDC", "Museo del Caribe");
        m.registrar("BAQ-CUL", "MAL", "Gran Malecón");
        m.registrar("BOG-MUS", "MOR", "Museo del Oro");
        m.registrar("BOG-MUS", "BOT", "Museo Botero");
        m.registrar("BOG-NAT", "MON", "Cerro de Monserrate");
        m.registrar("MDE-CUL", "PBO", "Plaza Botero");
        m.registrar("MDE-CUL", "C13", "Comuna 13");
        m.registrar("MDE-NAT", "GUA", "Peñol de Guatapé");
        m.registrar("ADZ-PLA", "JCY", "Johnny Cay");
        m.registrar("ADZ-PLA", "SPB", "Playa Spratt Bight");
        m.registrar("ADZ-PLA", "ACU", "El Acuario");
    }

    private static void cargarRutas(MapaTuristico m) {
        // Cartagena
        m.crearRuta("CAM", "CSF", 2);
        m.crearRuta("CAM", "PBL", 45);
        m.crearRuta("CAM", "ROS", 40);
        m.crearRuta("PBL", "ROS", 20);
        // Cartagena - Barranquilla - Santa Marta
        m.crearRuta("CAM", "MDC", 120);
        m.crearRuta("CSF", "MAL", 118);
        m.crearRuta("MDC", "MAL", 3);
        m.crearRuta("MAL", "QSP", 100);
        m.crearRuta("QSP", "TAY", 35);
        m.crearRuta("QSP", "MIN", 20);
        m.crearRuta("MIN", "TAY", 40);
        // Caribe - Andina
        m.crearRuta("CAM", "PBO", 610);
        m.crearRuta("MAL", "PBO", 760);
        m.crearRuta("QSP", "MOR", 950);
        m.crearRuta("PBO", "MOR", 415);
        // Medellín
        m.crearRuta("PBO", "C13", 5);
        m.crearRuta("PBO", "GUA", 80);
        m.crearRuta("C13", "GUA", 85);
        // Bogotá
        m.crearRuta("MOR", "BOT", 1);
        m.crearRuta("MOR", "MON", 3);
        m.crearRuta("BOT", "MON", 2);
        // San Andrés: rutas solo dentro de la isla
        m.crearRuta("JCY", "SPB", 2);
        m.crearRuta("SPB", "ACU", 8);
        m.crearRuta("JCY", "ACU", 6);
    }
}
