package it.uf.museo;

import java.util.ArrayList;
import java.util.List;

public class Visitatore {
    private final String codiceFiscale;
    private final String nome;
    private final String cognome;

    private final List<Prenotazione> prenotazioni = new ArrayList<>();

    public Visitatore(String codiceFiscale, String nome, String cognome) {
        this.codiceFiscale = codiceFiscale;
        this.nome = nome;
        this.cognome = cognome;
    }

    public String getCodiceFiscale() {
    	return codiceFiscale;
    	}
    
    public String getNome() {
    	return nome; 
    	}
    
    public String getCognome() {
    	return cognome; }

    void aggiungiPrenotazione(Prenotazione p) {
    	prenotazioni.add(p); 
    	}
    
    public List<Prenotazione> getPrenotazioni() {
    	return List.copyOf(prenotazioni); 
    	}
}
