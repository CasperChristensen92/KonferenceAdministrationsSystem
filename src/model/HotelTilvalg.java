package model;

public class HotelTilvalg {
    private String beskrivelse;
    private final double pris;

    protected HotelTilvalg(String beskrivelse, double pris) {
        this.beskrivelse = beskrivelse;
        this.pris = pris;
    }

    public double getPris() {
        return pris;
    }
}


