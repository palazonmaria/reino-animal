package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un mamífero.
 * Hereda de Animal y redefine algunos comportamientos.
 */
public class Mamifero extends Animal {

    /**
     * Constructor que crea un mamífero con un nombre.
     *
     * @param nombre nombre del mamífero
     */
    public Mamifero(String nombre) {
        // super(nombre): llamará al constructor del padre que recibe un String
        super(nombre);
        this.setNombre(nombre);
    }
    
    /**
     * Describe el tipo de reproducción de los mamíferos.
     */
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**
     * Describe cómo se relaciona el mamífero con otro animal.
     *
     * @param m animal con el que se relaciona
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.getNombre());
    }
}
