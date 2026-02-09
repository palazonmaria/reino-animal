package es.iesjoseplanes.ed1dawdist.tarea4;

/**
 * Clase principal del proyecto.
 * Se utiliza para probar el funcionamiento de las clases
 * que forman parte de la jerarquía del reino animal.
 */
public class Principal {

    /**
     * Método principal del programa.
     * En él se crean distintos objetos de tipo Animal, Mamifero,
     * Perro y Gato, y se realizan las pruebas.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        /*
        Esquema de clases de reino-animal
                          Animal
                            |
                            |
                        Mamifero
                        /       \
                       /         \
                  Perro          Gato
        */

        // Creación de objetos
        
        Animal animal = new Animal("Mika");

        Mamifero mamifero = new Mamifero("Dumbo");

        Perro toby = new Perro("Toby");

        Gato isidoro = new Gato("Isidoro");
        isidoro.setPelos(4);

        // Asignación polimórfica
        animal = isidoro;
        
        // Conversión explícita (casting)
        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        // Array de animales
        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        // Recorrido del array y comprobación de tipos
        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}
