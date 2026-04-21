import java.util.*;

class BakeryService {
    private Set<Produs> meniuSortat;
    private List<Produs> listaProduse;

//utilizatori
    private Map<String, Client> listaClienti;
    private Map<String, Vanzator> listaAngajati;
    private Sef sef;
    private Random random;

//constructor
    public BakeryService() {
        this.meniuSortat = new TreeSet<>();
        this.listaProduse = new ArrayList<>();
        this.listaClienti = new HashMap<>();
        this.listaAngajati = new HashMap<>();
        this.random = new Random();
//entitati predefinite
        sef = new Sef("Gună Adriana Nicoleta", "parola");
        listaAngajati.put("12345678", new Vanzator("Ana", "12345678"));
        creazaMeniuPredefinit();
    }

//meniu predefinit
    private void adaugaProdus(Produs p){
        meniuSortat.add(p);
        listaProduse.add(p);
    }
    private void creazaMeniuPredefinit() {
        adaugaProdus(new Paine("Țărănească", "Albă", 6.5,false));
        adaugaProdus(new Paine("Maia și Semințe", "Integrală", 12.0,false));
        adaugaProdus(new Patiserie("Croissant cu Unt",  5.0,true,false));
        adaugaProdus(new Patiserie("Melc cu Nucă",  6.0,true,false));
        adaugaProdus(new Prajitura("Amandină",  15.0,"Ciocolată",false));
        adaugaProdus(new Prajitura("Ecler cu Ciocolată", 14.0,"Ciocolată",false));
        adaugaProdus(new Prajitura("Albă ca Zăpada", 14.0,"Vanilie și lămâie",false));
    }

    public List<Produs> getMeniu(){
        return new ArrayList<>(meniuSortat);
    }

//metode pt utilizatori

    public String loginSauCreareClient (String telefon, String nume){
        if(listaClienti.containsKey(telefon)){
            return "Contul dvs. este OK.";
        }else{
            Client clientNou = new Client(nume, telefon);
            listaClienti.put(telefon, clientNou);
            return "Acum sunteți client fidel!";
        }
    }

    public boolean loginVanzator(String nume){
        return listaClienti.containsKey(nume);
    }

    public boolean loginSef (String parola){
        return sef.verificaParola(parola);
    }

    public void angajeazaVanzator(String nume, String cnp){
        if(!listaAngajati.containsKey(cnp)){
            listaAngajati.put(cnp, new Vanzator(nume, cnp));
        }
    }

//generare comanda random pentru vanzator

    public Comanda generareComandaRandom(){
        Comanda comandaRandom = new Comanda();
        int nrProduse =  random.nextInt(4)+1; //cate produse sa "primeasca" de la client(imaginar)

        for(int i = 0; i < nrProduse; i++){
            Produs p = listaProduse.get(random.nextInt(listaProduse.size())); //alegem random din lista de produse(pentru a simula o comanda)
            int cantitate = random.nextInt(2)+1;
            comandaRandom.adaugaProdus(p, cantitate);
        }
        return comandaRandom;
    }

}

