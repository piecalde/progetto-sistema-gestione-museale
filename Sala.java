package it.uf.museo;

public class Sala {
    private final int nSala;
    private final int capienzaMax;
    private StatoSala stato = StatoSala.Disponibile;

    public Sala(int nSala, int capienzaMax) {
        if (capienzaMax <= 0) throw new IllegalArgumentException("capienza <= 0");
        this.nSala = nSala;
        this.capienzaMax = capienzaMax;
    }

    public int getNSala() {
    	return nSala;
    	}
    
    public int getCapienzaMax() {
    	return capienzaMax; 
    	}
    
    public StatoSala getStato() {
    	return stato; 
    	}
    
    public void setStato(StatoSala stato) {
    	this.stato = stato; 
    	}

    public boolean verificaCapienza(Visita visita) {
        return visita.postiOccupati() <= capienzaMax;
    }
}
