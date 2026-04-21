class Paine extends Produs{
    private String tipFaina;

    public Paine(String nume,  String tipFaina, double pret, boolean editieLimitata) {
        super("Pâine " + nume + "(făină " + tipFaina + " )", pret, editieLimitata);
        this.tipFaina = tipFaina;
    }

}
