import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class BonFiscal {
    private static int cntID = 1;
    private int id;
    private Comanda comanda;
    private double total;

    public BonFiscal(Comanda comanda) {
        this.id = cntID++;
        this.comanda = comanda;
        this.total = comanda.calculeazaTotal();
    }

    public int getId(){
        return id;
    }

    public String genereazaBon(double sumaPrimita){
        StringBuilder bon = new StringBuilder();
        bon.append("--------------------------------------\n");
        bon.append("       BON FISCAL #").append(id).append("\n");
        bon.append("----------- NICO'S BAKERIA -----------\n\n");
        for(Map.Entry<Produs, Integer> entry : comanda.getCos().entrySet()){
            Produs p = entry.getKey();
            int cantitate = entry.getValue();

            double pretLinie = p.getPret()*cantitate;
            String numeProdusCantitate = cantitate + "x " + p.getNume();

            bon.append(String.format("%-25s %5.2f RON\n", numeProdusCantitate, pretLinie));
        }
        bon.append(String.format("TOTAL DE PLATĂ:             %5.2f RON\n", total));
        bon.append(String.format("SUMĂ ÎNCASATĂ:              %5.2f RON\n", sumaPrimita ));
        bon.append(String.format("REST:                       %5.2f RON\n", (sumaPrimita - total)) );
        bon.append("\n\n");
        bon.append("--------------------------------------\n");

        return bon.toString();
    }
}
