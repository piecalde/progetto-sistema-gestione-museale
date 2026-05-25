package it.uf.museo;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Inizializzazione
        Museo museo = new Museo("Uffizi");
        Sala sala1 = new Sala(1, 5);
        GuidaTuristica guida = new GuidaTuristica("Giulia", "Bianchi", 104);

        // Visita di domani dalle 10:00 alle 11:00, tipo Artistica, in Italiano
        LocalDateTime inizio = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime fine   = inizio.plusHours(1);

        Visita visita = new Visita(inizio, fine, 1001, sala1, TipoVisita.Artistica, Lingua.Italiano);
        visita.assegnaGuida(guida);
        museo.aggiungiVisita(visita);

        // Prenotazione
        Visitatore mario = new Visitatore("MRARSS80A01H501Z", "Mario", "Rossi");
        System.out.println("Posti totali: " + visita.postiTotali());
        
        // Mario prenota 3 persone con id 5001
        Prenotazione p1 = visita.prenotaVisita(mario, 3, 5001); 
        System.out.println("Prenotazione creata: id=" + p1.getIdPrenotazione() + ", nPersone=" + p1.getNumeroPersone());
        System.out.println("Posti occupati: " + visita.postiOccupati());
        System.out.println("Posti disponibili dopo: " + visita.postiDisponibili());

        // Tentativo overbooking (dovrebbe fallire)
        try {
            Visitatore luca = new Visitatore("LCLLCU80A01H501Z", "Luca", "Landi");
            visita.prenotaVisita(luca, 3, 5002); // 3 persone ma rimangono solo 2 posti
            System.out.println("ERRORE: overbooking non bloccato.");
        } catch (IllegalStateException ex) {
            System.out.println("Overbooking correttamente bloccato: " + ex.getMessage());
        }

        // Pagamento
        // 20,00€/persona = 2000 centesimi
        int importo = 3 * 2000; 
        Pagamento pag = new Pagamento(importo, TipoPagamento.CartaDiCredito);
        p1.aggiungiPagamento(pag);
        System.out.println("Pagamento iniziale: " + pag.getStato());

        // Confermo il pagamento
        pag.marcaConfermato();
        System.out.println("Pagamento dopo conferma: " + pag.getStato());
        System.out.println("Prenotazione pagata? " + p1.isPagata());

        // Emissione biglietti
        // id biglietto a partire da 1
        List<Biglietto> biglietti = p1.emettiBiglietti(1); 
        System.out.println("Biglietti emessi: " + biglietti.size());
        for (Biglietto b : biglietti) {
            System.out.println(" - Biglietto #" + b.getIdBiglietto() + " | data: " + b.getData() + " | stato: " + b.getStato());
        }

        // Dimostrazione scadenza biglietto
        if (!biglietti.isEmpty()) {
            Biglietto b0 = biglietti.get(0);
            b0.scadi();
            System.out.println("Biglietto #" + b0.getIdBiglietto() + " scaduto -> stato: " + b0.getStato());
        }

        // Riepilogo
        System.out.println("\nRIEPILOGO");
        System.out.println("Museo: " + museo.getNome());
        System.out.println("Visita codice " + visita.getCodice() + " in sala " + visita.getSala().getNSala());
        System.out.println("Prenotazioni totali per la visita: " + visita.getPrenotazioni().size());
        System.out.println("Posti disponibili finali: " + visita.postiDisponibili());
    }
}
