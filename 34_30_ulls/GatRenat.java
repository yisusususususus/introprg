/*
* Programa que es diu que ull te obert o que te tancat
* tambe et diu la seva posicio
*/
class UllDeGat {
        private boolean obert;

        public UllDeGat() {
                this.obert = false;
        }

        public UllDeGat(boolean obert) {
                this.obert = obert;
        }

        public void obret() {
                this.obert = true;
        }

        public void tancat() {
                this.obert = false;
        }

        public boolean esObert() {
                return obert;
        }
}

class GatRenat {
        private String posicio;
        private UllDeGat ullDret;
        private UllDeGat ullEsquerre;

        public GatRenat() {
                this.posicio = "estirat";
                this.ullDret = new UllDeGat();
                this.ullEsquerre = new UllDeGat();
        }

        public GatRenat(String posicio) {
                this.posicio = posicio;
                actualitzaUllsSegonsPosicio();
        }

private void actualitzaUllsSegonsPosicio() {
                if ("dret".equals(posicio)) {
                        ullDret.obret();
                        ullEsquerre.obret();
                } else if ("assegut".equals(posicio)) {
                        ullDret.obret();
                        ullEsquerre.tancat();
                } else if ("estirat".equals(posicio)) {
                        ullDret.tancat();
                        ullEsquerre.tancat();
                }
}

        public UllDeGat getUllDret() {
                return new UllDeGat(ullDret.esObert());
        }

        public UllDeGat getUllEsquerre() {
                return new UllDeGat(ullEsquerre.esObert());
        }

        public String getPosicio() {
                return posicio;
        }

        public void aixecat() {
                this.posicio = "dret";
                actualitzaUllsSegonsPosicio();
        }

        public void seu() {
                this.posicio = "assegut";
                actualitzaUllsSegonsPosicio();
        }

        public void estirat() {
                this.posicio = "estirat";
                actualitzaUllsSegonsPosicio();
        }

        public static void main(String[] args) {
                GatRenat renat = new GatRenat();
                UllDeGat ullDret = renat.getUllDret();
                UllDeGat ullEsquerre = renat.getUllEsquerre();
                System.out.printf("Quan està %s: %b + %b%n",
                        renat.getPosicio(),
                        renat.getUllDret().esObert(),
                        renat.getUllEsquerre().esObert());
                renat.seu();
                System.out.printf("Quan està %s: %b + %b%n",
                        renat.getPosicio(),
                        renat.getUllDret().esObert(),
                        renat.getUllEsquerre().esObert());
                renat.aixecat();
                System.out.printf("Quan està %s: %b + %b%n",
                        renat.getPosicio(),
                        renat.getUllDret().esObert(),
                        renat.getUllEsquerre().esObert());
                }
        }

