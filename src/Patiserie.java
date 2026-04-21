class Patiserie extends Produs {
    private boolean eDulce;

    public Patiserie(String nume, double pret, boolean eDulce, boolean editieLimitata) {
        super(nume, pret, editieLimitata);
        this.eDulce = eDulce;
    }
}
