import java.util.HashMap;
import java.util.Map;

class Comanda {
    private Map<Produs, Integer> cosCumparaturi;

    public Comanda(){
        cosCumparaturi = new HashMap<>();
    }

    public void adaugaProdus(Produs produs, int cantitate){
        cosCumparaturi.put(produs, cantitate);
    }

    public double calculeazaTotal() {
        double total = 0;
        for (Map.Entry<Produs, Integer> entry : cosCumparaturi.entrySet()) {
            Produs produs = entry.getKey();
            int cantitate = entry.getValue();

            total += produs.getPret() * cantitate;
        }
        return total;
    }

    public Map<Produs, Integer> getCos(){ return cosCumparaturi;}
    public boolean esteGoala() { return cosCumparaturi.isEmpty(); }
}
