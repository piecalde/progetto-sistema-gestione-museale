package it.uf.museo;

import java.time.LocalDateTime;

public class Biglietto {
    private final int idBiglietto;
    private final LocalDateTime data;
    private StatoBiglietto stato = StatoBiglietto.valido;

    public Biglietto(int idBiglietto, LocalDateTime data) {
        this.idBiglietto = idBiglietto;
        this.data = data;
    }

    public int getIdBiglietto() {
    	return idBiglietto; 
    	}
    
    public LocalDateTime getData() {
    	return data;
    	}
    
    public StatoBiglietto getStato() {
    	return stato;
    	}
    
    public void scadi() {
    	this.stato = StatoBiglietto.scaduto;
    	}

    
}
