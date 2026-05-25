package it.uf.museo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Prenotazione {
    private final int idPrenotazione;
    private final int nPersone;
    private final LocalDateTime data;

    private final Visita visita;
    private final Visitatore visitatore;

    private StatoPrenotazione stato = StatoPrenotazione.Attiva;

    private final List<Biglietto> biglietti = new ArrayList<>();
    private final List<Pagamento> pagamenti = new ArrayList<>();

    public Prenotazione(int idPrenotazione, int nPersone, LocalDateTime data,
                        Visita visita, Visitatore visitatore) {
        if (nPersone <= 0) throw new IllegalArgumentException("nPersone <= 0");
        this.idPrenotazione = idPrenotazione;
        this.nPersone = nPersone;
        this.data = data;
        this.visita = visita;
        this.visitatore = visitatore;
    }

    public int getIdPrenotazione() {
    	return idPrenotazione;
    	}
    
    public int getNumeroPersone() {
    	return nPersone;
    	}
    
    public LocalDateTime getData() {
    	return data;
    	}
    
    public Visita getVisita() {
    	return visita;
    	}
    
    public Visitatore getVisitatore() {
    	return visitatore;
    	}
    
    public StatoPrenotazione getStato() {
    	return stato;
    	}
    
    public void sospendi() {
    	this.stato = StatoPrenotazione.Sospesa;
    	}

    //Pagamenti
    public void aggiungiPagamento(Pagamento p) {
    	pagamenti.add(p); 
    	}

    public boolean isPagata() {
        for (Pagamento pg : pagamenti) {
            if (pg.getStato() == StatoPagamento.Confermato) {
                return true;
            }
        }
        return false;
    }

    public List<Pagamento> getPagamenti() {
    	return List.copyOf(pagamenti);
    	}
 
    //Biglietti
    public List<Biglietto> emettiBiglietti(int startingTicketId) {
        if (!isPagata())
            throw new IllegalStateException("Non puoi emettere biglietti senza pagamento confermato");
        if (!biglietti.isEmpty())
            return List.copyOf(biglietti);

        for (int i = 0; i < nPersone; i++) {
            biglietti.add(new Biglietto(startingTicketId + i, LocalDateTime.now()));
        }
        return List.copyOf(biglietti);
    }

    public List<Biglietto> getBiglietti() { return List.copyOf(biglietti); }
}
