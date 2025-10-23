import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Catalogo {
    private ArrayList<Melodia> melodias;
    private String [] generos = {"romantica", "infantil", "ranchera", "pop", "disco", "clasica","rock", "cumbia", "regional", "metal",
                                "reggaton","reggae","rap","electronica"};

    public Catalogo() {
        melodias = new ArrayList<>();
    }


    public String getListaDeMelodias() {
        String melodiasLista = "";
        for( Melodia melodia : melodias) {
            melodiasLista += melodia.toString();
        }
        return melodiasLista;
    }

    public float getPrecioTotal() {
        return (float) melodias.stream()
                .mapToDouble(Melodia::getPrecio)
                .sum();
    }

    public int cuantosArtistasDiferentesHay() {
        return (int) melodias.stream()
                .map(Melodia::getCantante)
                .distinct()
                .count();
    }

    public ArrayList<String> cualesArtistasDiferentesHay() {
        return melodias.stream()
                .map(Melodia::getCantante)
                .distinct()
                .collect(java.util.stream.Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<String> getGenerosEnCatalogo() {
            return melodias.stream()
                    .map(m -> m.getGenero())
                    .distinct()
                    .collect(java.util.stream.Collectors.toCollection(ArrayList::new));
        }


    public ArrayList<Melodia> getListaMelodiasPorGenero(String genero) {
        return melodias.stream()
                .filter(m -> m.getGenero().equals(genero))
                .collect(java.util.stream.Collectors.toCollection(ArrayList::new));
    }



    public void agregarMelodia(Melodia melodia) {
        melodias.add(melodia);
    }
}
