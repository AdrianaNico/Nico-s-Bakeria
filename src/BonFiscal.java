import java.util.ArrayList;
import java.util.List;

class BonFiscal {
    private static int cntID = 1;
    private int id;
    private List<Produs> produse;
    private double total;

    public BonFiscal(int id, List<Produs> produse, double total) {
        this.id = id;
        this.produse = new ArrayList<>(produse);
        this.total = total;
    }

    public String genereazaBon(double sumaPrimita){
        StringBuilder bon = new StringBuilder();
        bon.append("--------------------------------------\n");
        bon.append("       BON FISCAL #").append(id).append("\n");
        bon.append("----------- NICO'S BAKERIA -----------\n\n");
        for(Produs p : produse){
            bon.append(String.format("%-25s %5.2f RON\n",p.getNume(), p.getPret()) );
        }
        bon.append(String.format("TOTAL DE PLATĂ:             %5.2f RON\n", total));
        bon.append(String.format("SUMĂ ÎNCASATĂ:              %5.2f RON\n", sumaPrimita ));
        bon.append(String.format("REST:                       %5.2f RON\n", (sumaPrimita - total)) );
        bon.append("\n\n");
        bon.append("--------------------------------------\n");

        return bon.toString();
    }
}
