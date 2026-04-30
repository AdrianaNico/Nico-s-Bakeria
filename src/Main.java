import java.io.Console;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


    //----deschidem baza de date
        DatabaseConfiguration.getDatabaseConfiguration();

        BakeryService brutarie = new BakeryService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("------------------------------------");
        System.out.println("   🍞 BUN VENIT LA BRUTĂRIE! 🥐     ");
        System.out.println("------------------------------------");

        boolean inBrutarie = true;

        while (inBrutarie) {
            System.out.println("\nAlegeți Rolul:");
            System.out.println("1. Client ");
            System.out.println("2. Vânzător ");
            System.out.println("3. Șef ");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int optiune = scanner.nextInt();

            switch (optiune) {
                case 1:
                    ruleazaClient(brutarie, scanner);
                    break;
                case 2:
                    ruleazaVanzator(brutarie, scanner);
                    break;
                case 3:
                    ruleazaSef(brutarie, scanner);
                    break;
                case 0:
                    inBrutarie = false;
                    System.out.println("\nVă mai așteptăm la Nico's Bakeria!🥨");
                    break;
                default:
                    System.out.println("Opțiune invalidă! Alege altceva.");

            }
        }
    }

    private static void ruleazaClient(BakeryService brutarie, Scanner scanner) {
        System.out.println("\n--- 🛒 INTERFAȚĂ CLIENT ---");

        boolean interfataClient = true;

        while (interfataClient) {
            System.out.println("\nAlegeți Acțiunea:");
            System.out.println("1. Comandă ");
            System.out.println("2. Contul meu ");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int optiune = scanner.nextInt();

            switch (optiune) {
                case 1:
                    plaseazaComanda(brutarie, scanner);
                    break;
                case 2:
                    vizualizeazaCont(brutarie, scanner);
                    break;
                case 0:
                    interfataClient = false;
                    System.out.println("\nVă mai așteptăm la Nico's Bakeria!🥨");
                    break;
                default:
                    System.out.println("Opțiune invalidă! Alege altceva.");
            }
        }

    }

    private static void plaseazaComanda(BakeryService brutarie, Scanner scanner) {
        System.out.println("\n--- 📝 PLASARE COMANDĂ ---");
        Comanda comandaCurenta = new Comanda();
        List<Produs> meniu = brutarie.getMeniu();

//adaugarea produselor in cos
        while (true) {

            //afisam meniul
            System.out.println("✔️MENIU:");
            for (int i = 0; i < meniu.size(); i++) {
                System.out.println((i + 1) + ". " + meniu.get(i).toString());
            }

            System.out.print("\nIntroduceți numărul produsului (sau 0 pentru a merge la plată): ");
            int alegere = scanner.nextInt();

            if (alegere == 0) {
                break; //iesim si finalizam comanda
            }

            if (alegere > 0 && alegere <= meniu.size()) { //daca s a ales corect produsul, il punem in cos(+cantitatea)
                Produs produsAles = meniu.get(alegere - 1);
                System.out.print("Cantitatea dorită(" + produsAles.getNume() + "): ");
                int cantitate = scanner.nextInt();
                comandaCurenta.adaugaProdus(produsAles, cantitate);

                System.out.println("➕Am adăugat " + cantitate + "x" + produsAles.getNume() + " în coș\n");
            } else {
                System.out.println("❌ Produs inexistent! Vă rugăm alegeți un număr valid din meniu.");
            }

        }
        double totalPlata = comandaCurenta.calculeazaTotal();
        if (totalPlata > 0) {
            proceseazaPlataBon(comandaCurenta, brutarie, scanner);
        } else {
            System.out.println("\nNu ați adăugat nimic în coș. Comanda anulată.");
        }


    }

    //informam clientul cat are de plata, cerem banii si dam bon
    private static void proceseazaPlataBon(Comanda comanda, BakeryService brutarie, Scanner scanner) {
        double total = comanda.calculeazaTotal();
        System.out.printf("\n💰 Total de plată: %.2f RON\n", total);
        System.out.print("Introduceți suma platită: ");

        double sumaPlatita = scanner.nextDouble();

//bucla daca nu da suficienti bani
        while (sumaPlatita < total) {
            System.out.printf("❌ Suma insuficientă! Mai trebuie %.2f RON.\n", (total - sumaPlatita));
            System.out.print("Introduceți restul: ");
            sumaPlatita += scanner.nextDouble(); // adaugam restul de bani platiti
        }


//inainte sa printam bonul, verificam daca clientul este logat

        System.out.println("\nIntroduceți numarul de telefon si numele pentru login sau creare cont(sau 0 pentru fără cont): ");
        System.out.print("---📞Număr de telefon: ");
        String nrTelefon = scanner.next();
        System.out.print("---👤Nume: ");
        String nume = scanner.next();


        BonFiscal bon = new BonFiscal(comanda);

        if (!nrTelefon.equals("0") && !nume.equals("0")) {
            brutarie.loginSauCreareClient(nrTelefon, nume);

//  acordam punctele de fidelitate
            Client client = brutarie.getClient(nrTelefon);
            client.adaugaPuncte(total);
            client.adaugaInIstoric(bon.getId(), total);
        }


        System.out.println(bon.genereazaBon(sumaPlatita));
    }

    private static void vizualizeazaCont(BakeryService brutarie, Scanner scanner) {
        System.out.print("\n📞Introduceți numărul de telefon asociat contului: ");
        String nrTelefon = scanner.next();
        if (brutarie.existaClient(nrTelefon)) {
            Client client = brutarie.getClient(nrTelefon);
            String cont = client.afiseazaContClient();
            System.out.println("\n" + cont);
        } else {
            System.out.println("\n Nu există cont asociat acestui număr de telefon!");
        }
    }


    private static void ruleazaVanzator(BakeryService brutarie, Scanner scanner) {
        System.out.println("\n--- 🛒 INTERFAȚĂ VÂNZĂTOR ---");

        boolean loginVanzator = false;

        while (!loginVanzator) {
            System.out.print("Introduceți CNP-ul pentru conectare: ");
            String cnp = scanner.next();

            loginVanzator = brutarie.loginVanzator(cnp);

            if (!loginVanzator) {
                System.out.println("❌ CNP inexistent în baza de date a angajaților! Mai încercați.\n");
            } else {
                System.out.println("✅ Logare reușită! Bun venit la muncă, " + brutarie.getNumeVanzator(cnp) + "!");
            }
        }

        boolean interfataVanzator = true;

        while (interfataVanzator) {
            System.out.println("\nAlegeți Acțiunea:");
            System.out.println("1. Preia comandă ");
            System.out.println("2. Profilul meu ");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int optiune = scanner.nextInt();

            switch (optiune) {
                case 1:
                    preiaComanda(brutarie, scanner);
                    break;
                case 2:
                    vizualizeazaProfil(brutarie, scanner);
                    break;
                case 0:
                    interfataVanzator = false;
                    System.out.println("\nLa revedere!❤️");
                    break;
                default:
                    System.out.println("Opțiune invalidă! Alege altceva.");
            }
        }
    }


    private static void preiaComanda(BakeryService brutarie, Scanner scanner) {
        Comanda comandaRandom = brutarie.generareComandaRandom();

        double total = comandaRandom.calculeazaTotal();
        System.out.printf("\n💰 Totalul va fi de: %.2f RON\n", total);
        System.out.print("Introduceți suma primită de la client: ");

        double sumaPrimita = scanner.nextDouble();

        //bucla daca nu da suficienti bani
        while (sumaPrimita < total) {
            System.out.printf("❌ Suma insuficientă! Mai trebuie %.2f RON.\n", (total - sumaPrimita));
            System.out.print("Introduceți suma primită de la client: ");
            sumaPrimita = scanner.nextDouble(); // cerem iar banii
        }


        //inregistram clientul pentru a i oferi puncte de fideliate

        //

        //scoatem bon
        BonFiscal bon = new BonFiscal(comandaRandom);

        System.out.println(bon.genereazaBon(sumaPrimita));
    }

    private static void vizualizeazaProfil(BakeryService brutarie, Scanner scanner) {
        System.out.print("\nIntroduceți CNP-ul dvs.: ");
        String cnp = scanner.next();
        if (brutarie.loginVanzator(cnp)) {
            Vanzator vanzator = brutarie.getVanzator(cnp);
            System.out.println(vanzator.afiseazaProfil());
        }else{
            System.out.println("Acest CNP nu aparține niciunui vânzător!");
        }
    }


    private static void ruleazaSef(BakeryService brutarie, Scanner scanner){
        System.out.println("\n--- 💼 INTERFAȚĂ ȘEF ---");
        System.out.println("Introduceți parola pentru a vă loga(sau 0 pentru a ieși): ");
        boolean sefLogged = false;
//ne asiguram ca seful este cel care se logheaza
        while(!sefLogged){
            String parola = scanner.next();
            if( parola.equals("0")){
                System.out.println("\nIeșire din interfața șefului...");
                return;
            }
            sefLogged = brutarie.loginSef(parola);

            if(!sefLogged){
                System.out.print("❌ Parolă incorectă! Mai încercați (sau 0 pentru a ieși): ");
            }else{
                System.out.println("✅ Logare reușită!");
            }

        }

        boolean interfataSef = true;

        while(interfataSef){
            System.out.println("\nAlegeți Acțiunea:");
            System.out.println("1. Angajează vânzător nou");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int optiune = scanner.nextInt();

            switch (optiune){
                case 1:
                    angajeazaVanzatorNou(brutarie, scanner);
                    break;
                case 0:
                    interfataSef = false;
                    System.out.println("\nLa revedere, Șefu'!💼");
                    break;
                default:
                    System.out.println("Opțiune invalidă! Alege altceva.");
            }
        }
    }

    private static void angajeazaVanzatorNou(BakeryService brutarie, Scanner scanner){
        System.out.println("\n--- 📝 ANGAJARE VÂNZĂTOR ---");
        System.out.print("Introduceți numele noului angajat: ");
        String nume = scanner.next();

        System.out.print("Introduceți CNP-ul noului angajat: ");
        String cnp = scanner.next();

        brutarie.angajeazaVanzator(nume, cnp);
    }
}


//a ramas sa fac in meniu:
//OK  !!! de mutat functiile din main in clase !!!

//OK--inainte de bon, intreb daca are card(switch)
//------DA/ NU aceeasi functie de login in brutarie. Apoi adaug punctele la contul aferent

//OK afisam detaliile contului:
//---intrebam daca are cont si logam sau creem cont, APOI afisam contul din client

//----ruleaza vanzator:
//OK verificam daca exista in lista de vanzatori
//OK daca da, atunci poate sa aleaga(switch) sa primeasca un client( genereaza client random) sau sa iasa.

//OK de adaugat data angajarii vanzator

//OK
//----ruleaza sef
// verificam dac este seful pe bune(daca stie parola) -loginsef in brutarie
//el poate sa angajeze - brutarie angajeaza vanzator



//---adaugam puncte de fidelitate pentru comanda random
// de facut cnp ul/parola invizibila(vanzator si sef)->UI
//da afara un vanzator