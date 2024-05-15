
/*
* Les classes Vehicle, Lloguer i Client amb accessors per a les seves propietats, assegurant getters i setters per a les propietats no estàtiques i definint les relacions necessàries, com ara la relació entre Lloguer i Vehicle. En Client, assegura't que es pugui afegir un lloguer a la llista de lloguers del client.
*/
public class Vehicle {
        public static int BASIC = 1;
        public static int GENERAL = 2;
        public static int LUXE = 3;
        private String marca;
        private String model;
        private int categoria;
        public Vehicle(String marca, String model, int categoria) {
                this.marca = marca;
                this.model = model;
                this.categoria = categoria;
        }
        public String getMarca() { 
                return this.marca;
        }
        public String getModel() { 
                return this.model;
        }
        public int getCategoria() { 
                return this.categoria;
        }
        public void setMarca(String marca) {
                this.marca = marca;
        }
        public void setModel(String model) {
                this.model = model;
        }
        public void setCategoria(int categoria) {
                this.categoria = categoria;
        }
}

