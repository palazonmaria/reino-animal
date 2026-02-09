package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase que representa un gato.
 * Es un tipo de mamífero con comportamientos específicos.
 */
public class Gato extends Mamifero {

    /**
     * Número de pelos del gato.
     */
    private int pelos;

    /**
     * Constructor que crea un gato con un nombre.
     *
     * @param nombre nombre del gato
     */
    public Gato(String nombre) {
        // super(nombre): llamará al constructor del padre que recibe un String
        super(nombre);
        this.setNombre(nombre);
    }

    /**
     * Describe el hábito de sueño del gato.
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Acción característica de los gatos.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Describe cómo se relaciona el gato con otro animal.
     *
     * @param p animal con el que se relaciona
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.getNombre());
    }

    /**
     * Obtiene el número de pelos del gato.
     *
     * @return número de pelos
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Establece el número de pelos del gato.
     *
     * @param pelos número de pelos a asignar
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }

}
