import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class Vanzator extends Persoana {
    String cnp;
    private LocalDate dataAngajarii;

    public Vanzator(String nume, String cnp) {
        super(nume);
        this.cnp = cnp;
        this.dataAngajarii = LocalDate.now();
    }
//constructor pentru a introduce angajat din cod
    public Vanzator(String nume, String cnp, LocalDate dataAngajarii) {
        super(nume);
        this.cnp = cnp;
        this.dataAngajarii = dataAngajarii;
    }

    public String getVechime(){
        LocalDate azi = LocalDate.now();

        Period vechime = Period.between(dataAngajarii, azi);

        int ani = vechime.getYears();
        int luni = vechime.getMonths();
        int zile = vechime.getDays();

        return ani + " ani " + luni + " luni " + zile + " zile ";
    }

    public String afiseazaProfil(){
        StringBuilder profil =new StringBuilder();
        profil.append("-----‍🧑🏼‍🍳PROFIL VÂNZĂTOR-----");
        profil.append("\n").append("👤Nume: ").append(nume).append("\n");
        profil.append("CNP: ").append(cnp).append("\n");
        profil.append("Număr de zile de angajare: ").append(getVechime());


        return profil.toString();
    }
}