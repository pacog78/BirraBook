package pacogonzalez.birrabook.model;

public class Birra {

    private long id;
    private String nombre;
    private String tipo;
    private String nacionalidad;
    private String ibu;
    private String alcohol;
    private String descripcion;

    public Birra(){ }

    public Birra (long id, String nombre, String tipo, String nacionalidad, String ibu, String alcohol, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.nacionalidad = nacionalidad;
        this.ibu = ibu;
        this.alcohol = alcohol;
        this.descripcion = descripcion;
    }

    public long getId() { return id; }

    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo;}

    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNacionalidad() { return nacionalidad; }

    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public String getIbu() { return ibu; }

    public void setIbu(String ibu) { this.ibu = ibu; }

    public String getAlcohol() { return alcohol; }

    public void setAlcohol(String alcohol) {this.alcohol = alcohol;}

    public String getDescripcion() { return descripcion; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
