package eser10dic_cellulare;

public class Cellulare {

	private double creditoDisponibile;
    private int chiamateEffettuate;
    private double tariffa;

    public Cellulare() {
        creditoDisponibile = 0;
        chiamateEffettuate = 0;
        tariffa = 0;
    }

public void ricarica(double importo) {

    if (importo == 5 || importo == 10 || importo == 25) {

        creditoDisponibile = creditoDisponibile + importo;

        System.out.println("Ricarica effettuata!");
        System.out.println("Credito disponibile: " + creditoDisponibile);

    } else {

        System.out.println("Importo non valido!");

    }
}
public void impostaTariffa(double nuovaTariffa) {

    if (nuovaTariffa > 0) {

        tariffa = nuovaTariffa;

        System.out.println("Tariffa impostata!");

    } else {

        System.out.println("Tariffa non valida!");

    }
}
public boolean controllaCreditoETariffa() {
    if (creditoDisponibile > 0 && tariffa > 0) {
        return true;
    } else {
        return false;
    }
}

public void chiama(String numero, int minuti) {
	
	if (minuti <= 0) {
	    System.out.println("Durata chiamata non valida!");
	    return;
	}
    if (creditoDisponibile > 0 && tariffa > 0) {
    	

        double costo = (tariffa * minuti) / 100;

     

        if (creditoDisponibile >= costo) {
        	chiamateEffettuate++;

            creditoDisponibile = creditoDisponibile - costo;

            System.out.println("Chiamata effettuata!");
            System.out.println("Numero chiamato: " + numero);
            System.out.println("Costo: " + costo);

        } else {

           

            System.out.println("SMS: Chiamata interrotta!");
            System.out.println("Credito esaurito!");

        }

    } else {

        System.out.println("Credito o tariffa non disponibili!");

    }
}
public void visualizzaCredito() {
    System.out.println("Credito disponibile: " + creditoDisponibile);
}

public void visualizzaChiamate() {
    System.out.println("Chiamate effettuate: " + chiamateEffettuate);
}

public void azzeraChiamate() {
    chiamateEffettuate = 0;
    System.out.println("Contatore chiamate azzerato!");
}
}