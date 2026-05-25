package it.uf.museo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Visita {
    private final LocalDateTime orarioInizio;
    private final LocalDateTime orarioFine;
    private final int codice;
    private final TipoVisita tipo;
    private final Lingua lingua;

    private final Sala sala;
    private GuidaTuristica guida;

    private StatoVisita stato = StatoVisita.Iniziata;
    private final List<Prenotazione> prenotazioni = new ArrayList<>();

    public Visita(LocalDateTime orarioInizio,LocalDateTime orarioFine,int codice,Sala sala,TipoVisita tipo,Lingua lingua) {
        if (orarioFine.isBefore(orarioInizio))
            throw new IllegalArgumentException("fine prima di inizio");
        this.orarioInizio = orarioInizio;
        this.orarioFine = orarioFine;
        this.codice = codice;
        this.sala = sala;
        this.tipo = tipo;
        this.lingua = lingua;
    }

    public LocalDateTime getOrarioInizio() {
    	return orarioInizio;
    	}
    
    public LocalDateTime getOrarioFine() {
    	return orarioFine;
    	}
    
    public int getCodice() {
    	return codice;
    	}
    
    public Sala getSala() {
    	return sala; 
    	}
    
    public TipoVisita getTipo() {
    	return tipo; 
    	}
    
    public Lingua getLingua() {
    	return lingua; 
    	}
    
    public StatoVisita getStato() {
    	return stato; 
    	}
    
    public void setStato(StatoVisita stato) {
    	this.stato = stato; 
    	}

    public void assegnaGuida(GuidaTuristica guida) {
    	// Assegno la guida a questa visita
    	this.guida = guida;
    	
    	 // Se la guida esiste aggiungo questa visita alla sua lista
        if (guida != null) guida.assegnaVisita(this);
    }
    public GuidaTuristica getGuida() {
    	return guida;
    	}

    //capienza e prenotazioni 
    public int postiTotali() {
    	return sala.getCapienzaMax();
    	}

    public int postiOccupati() {
        int tot = 0;
        for (Prenotazione p : prenotazioni)
            tot += p.getNumeroPersone();
        return tot;
    }


    public int postiDisponibili() { return Math.max(0, postiTotali() - postiOccupati()); }

    public boolean puoAccettare(int nPersone) {
        return nPersone > 0 && nPersone <= postiDisponibili();
    }

    public Prenotazione prenotaVisita(Visitatore v, int nPersone, int idPrenotazione) {
        
    	// Controllo che ci sia spazio disponibile
    	if (!puoAccettare(nPersone)) throw new IllegalStateException("Capienza insufficiente");
        
    	// Creo una nuova prenotazione
    	Prenotazione p = new Prenotazione(idPrenotazione, nPersone, LocalDateTime.now(), this, v);
        prenotazioni.add(p);
        v.aggiungiPrenotazione(p);
        return p;
    }

    public void annullaPrenotazione(Prenotazione p) {
        prenotazioni.remove(p);
    }

    public List<Prenotazione> getPrenotazioni() {
    	return List.copyOf(prenotazioni);
    	}
}
