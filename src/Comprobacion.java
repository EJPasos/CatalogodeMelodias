import java.util.Scanner;

public class Comprobacion {

    public static String [] GENEROS = {"romantica", "infantil", "ranchera", "pop", "disco", "clasica","rock", "cumbia", "regional", "metal",
            "reggaton","reggae","rap","electronica"};

    Scanner leerCadenas = new Scanner(System.in);
    Scanner leerNumeros = new Scanner(System.in);
     Catalogo catalogo = new Catalogo();


     public void capturarMelodias() {
         Melodia melodia;
         System.out.println("Ingrese el nombre del melodia: ");
         String nombre = leerCadenas.nextLine();
         System.out.println("Ingrese compositor: ");
         String compositor = leerCadenas.nextLine();
         System.out.println("Seleccione el genero: ");
         for(int i = 0 ; i < GENEROS.length ; i++) {
             System.out.println(i + ". " + GENEROS[i]);
         }
         int indice = leerNumeros.nextInt();
         System.out.println("Ingrese el cantante del melodia: ");
         String cantante = leerCadenas.nextLine();
         System.out.println("Ingrese el año del melodia: ");
         int anio = leerNumeros.nextInt();
         System.out.println("Ingrese el precio del melodia: ");
         float precio = leerNumeros.nextFloat();
         System.out.println("Ingrese el formato del melodia: ");
         String formato = leerCadenas.nextLine();

         catalogo.agregarMelodia(new Melodia(nombre,compositor,cantante,GENEROS[indice],anio,precio, formato));


     }

     public void mostrarMelodias() {
         System.out.println("Todo el catalogo de melodías ");
         System.out.println(catalogo.getListaDeMelodias());
     }

     public static  void main(String[] args) {
         Comprobacion comprobacion = new Comprobacion();
         int opcion = 0;
         Scanner leer = new Scanner(System.in);
         do {
             System.out.println("1. Agregar melodía");
             System.out.println("2. Mostrar melodías");
             System.out.println("3. Mostrar precio total del catalogo");
             System.out.println("4. Mostrar cuantos y cuales artistas diferentes");
             System.out.println("5. Mostrar cantidad de melodías por género");
             System.out.println("6. Mostrar géneros disponibles en el catálogo");
             System.out.println("9. Salir");
             System.out.println("Seleccione una opción: ");
             opcion = leer.nextInt();

             switch (opcion) {
                    case 1:
                        comprobacion.capturarMelodias();
                        break;
                    case 2:
                        comprobacion.mostrarMelodias();
                        break;
                    case 3:
                        System.out.println("El precio total del catalogo es: " + comprobacion.catalogo.getPrecioTotal());
                        break;
                    case 4:
                        System.out.println("Cantidad de artistas diferentes: " + comprobacion.catalogo.cuantosArtistasDiferentesHay());
                        System.out.println("Artistas diferentes: " + comprobacion.catalogo.cualesArtistasDiferentesHay());
                        break;
                    case 5:
                        System.out.println("Quené género desea consultar?");
                        System.out.println("Seleccione el genero: ");
                        for(int i = 0 ; i < comprobacion.catalogo.getGenerosEnCatalogo().size() ; i++) {
                            System.out.println(i + ". " + comprobacion.catalogo.getGenerosEnCatalogo().get(i));
                        }
                        opcion = leer.nextInt();
                        String genero = comprobacion.catalogo.getGenerosEnCatalogo().get(opcion);
                        System.out.println("Melodías del género " + genero + ": ");
                        System.out.println(comprobacion.catalogo.getListaMelodiasPorGenero(genero));
                        break;
                    case 6:
                        System.out.println("Géneros disponibles en el catálogo: " + comprobacion.catalogo.getGenerosEnCatalogo());
                        break;
                    case 9:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no valida, intente de nuevo.");
             }
         } while (opcion != 9);

     }
}
