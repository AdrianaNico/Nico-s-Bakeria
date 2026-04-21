class Prajitura extends Produs{
    private String tipCrema;

    public Prajitura(String nume, double pret, String tipCrema, boolean editieLimitata) {
        super(nume, pret, editieLimitata);
        this.tipCrema = tipCrema;
    }
}
