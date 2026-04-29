import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

class Client extends Persoana {
    private String telefon;
    private double puncteFidelitate;
    private Map<Integer, Double> istoricComenzi;

    public Client(String nume, String telefon ) {
        super(nume);
        this.telefon = telefon;
        this.puncteFidelitate = 0;
        this.istoricComenzi = new LinkedHashMap<>(); //pt a pastra ordinea
    }

    public String getTelefon() {return telefon;}
    public double getPuncteFidelitate() {return puncteFidelitate; }


    public void adaugaPuncte(double sumaCheltuita){
        this.puncteFidelitate += sumaCheltuita; // 1pct = 1 leu
    }

    public void adaugaInIstoric(int idBon, Double sumaPlatita){
        istoricComenzi.put(idBon, sumaPlatita);
    }

    public String afiseazaContClient(){
        StringBuilder cont = new StringBuilder();
        cont.append("-----CONT CLIENT-----");
        cont.append("\n").append("👤Nume: ").append(nume).append("\n");
        cont.append("📞Telefon: ").append(telefon).append("\n");
        cont.append(String.format("Puncte fidelitate: %.2f puncte\n", puncteFidelitate));
        cont.append("--- Istoric Comenzi🛒 ---\n");
        if(istoricComenzi.isEmpty()){
            cont.append("Nu ai efectuat nicio comandă.");
        }
        else{
            istoricComenzi.forEach((idBon, detalii)->{
                cont.append("Bon #").append(idBon).append(":   ").append(detalii).append(" RON ").append("\n");
            });
        }

        return cont.toString();
    }
}
