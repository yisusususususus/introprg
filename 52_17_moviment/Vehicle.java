/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
public class Vehicle {
    public static final int BASIC = 1;
    public static final int GENERAL = 2;
    public static final int LUXE = 3;
    
    private String model;
    private String marca;
    private int categoria;

    public Vehicle(String marca, String model, int categoria) {
        this.marca = marca;
        this.model = model;
        this.categoria = categoria;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }
}

