/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
public class Vehicle {
    public enum Categoria { BASIC, GENERAL, LUXE }
    
    private String marca;
    private String model;
    private Categoria categoria;
    
    public Vehicle(String marca, String model, int categoria) {
        this.marca = marca;
        this.model = model;
        setCategoria(categoria);
    }
    
    public String getMarca() {
        return marca;
    }
    
    public String getModel() {
        return model;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setMarca(String marca) {
        this.marca = marca;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    public void setCategoria(int categoria) {
        switch (categoria) {
            case 1:
                this.categoria = Categoria.BASIC;
                break;
            case 2:
                this.categoria = Categoria.GENERAL;
                break;
            case 3:
                this.categoria = Categoria.LUXE;
                break;
            default:
		this.categoria = Categoria.BASIC;
        }
    }
}
