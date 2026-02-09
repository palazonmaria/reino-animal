package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase base que representa un animal genérico.
 * Define atributos y comportamientos comunes a todos los animales.
 */
public class Animal {

    /**
     * Nombre del animal.
     */
    private String nombre;
    
    /**
     * Constructor que crea un animal asignándole un nombre.
     *
     * @param nombre nombre del animal
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Indica que el animal necesita alimentarse para sobrevivir.
     */
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }
    
    /**
     * Indica la necesidad de descanso del animal.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }
    
    /**
     * Describe el proceso de reproducción del animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Describe cómo se relaciona el animal con otro animal.
     *
     * @param a animal con el que se relaciona
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Devuelve una representación textual del animal.
     *
     * @return nombre del animal
     */
    @Override
    public String toString() {
        return this.getNombre();
    }

    /**
     * Obtiene el nombre del animal.
     *
     * @return nombre del animal
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del animal.
     *
     * @param nombre nuevo nombre del animal
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
