class Sef extends Persoana {

    //boolean isLogged;
    private String parola;

    protected Sef(String nume, String parola) {
        super(nume);
        this.parola = parola;
    }

    public boolean verificaParola( String parola){
        return this.parola.equals(parola);
    }
}
