abstract class Produs implements Comparable<Produs>{
    protected String nume;
    protected double pret;
    protected boolean editieLimitata;


    public Produs(String nume, double pret, boolean editieLimitata) {
        this.nume = nume;
        this.pret = pret;
        this.editieLimitata = editieLimitata;
    }

    public String getNume() { return nume; }
    public double getPret() { return pret; }

    public boolean isEditieLimitata() { return editieLimitata; }

    @Override
    public int compareTo(Produs altProdus){
        return Double.compare(this.pret, altProdus.pret);
    }

    @Override
    public String toString(){
        return nume + " - " + pret + " RON";
    }
}
