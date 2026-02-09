package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un perro.
 * Es un mamífero con comportamientos como ladrar y gruñir.
 */
public class Perro extends Mamifero {
    
    /**
     * Constructor que crea un perro con un nombre.
     *
     * @param nombre nombre del perro
     */
    public Perro(String nombre) {
        // super(nombre): llamará al constructor del padre que recibe un String
        super(nombre);
        this.setNombre(nombre);
    }
    
    /**
     * Describe el descanso del perro según su actividad.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    /**
     * Acción característica del perro.
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Acción sonora característica del perro.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Describe cómo se relaciona el perro con otro animal.
     *
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.getNombre());
    }


}
