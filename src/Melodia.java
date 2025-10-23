public class Melodia {
    String nombre, compositor, cantante, genero, formato;
    int anioDeGrabacion;
    float precio;

    public Melodia(String nombre, String compositor, String cantante, String genero, int anioDeGrabacion, float precio, String formato) {
        this.nombre = nombre;
        this.compositor = compositor;
        this.cantante = cantante;
        this.genero = genero;
        this.anioDeGrabacion = anioDeGrabacion;
        this.precio = precio;
        this.formato = formato;

    }

    public String getCompositor() {
        return compositor;
    }

    public void setCompositor(String compositor) {
        this.compositor = compositor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public int getAnioDeGrabacion() {
        return anioDeGrabacion;
    }

    public void setAnioDeGrabacion(int anioDeGrabacion) {
        this.anioDeGrabacion = anioDeGrabacion;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Melodia{" +
                "Nombre='" + nombre + '\'' +
                ", Compositor='" + compositor + '\'' +
                ", Cantante='" + cantante + '\'' +
                ", Genero='" + genero + '\'' +
                ", Formato='" + formato + '\'' +
                ", Año De Grabación=" + anioDeGrabacion +
                ", Precio=" + precio +
                '}';
    }
}
