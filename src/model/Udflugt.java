package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Udflugt {
    private String navn;
    private LocalDate dato;
    private double pris;
    private boolean forplejning;
    private String sted;
    private ArrayList<Ledsager> ledsagere = new ArrayList<>();

    protected Udflugt(String navn, LocalDate dato, double pris, boolean forplejning, String sted) {
        this.navn = navn;
        this.dato = dato;
        this.pris = pris;
        this.forplejning = forplejning;
        this.sted = sted;
    }
    public void addLedsager(Ledsager ledsager){
        if (!ledsagere.contains(ledsager)){
            ledsagere.add(ledsager);
        }
    }

    public double getPris() {
        return pris;
    }
}
