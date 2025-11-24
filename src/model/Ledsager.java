package model;

import java.util.ArrayList;

public class Ledsager {
    private String navn;
    private final ArrayList<Udflugt> udflugter = new ArrayList<>();

    protected Ledsager(String navn, ArrayList<Udflugt> udflugter){
        this.navn = navn;
        this.udflugter.addAll(udflugter);
        for (Udflugt udflugt : udflugter) {
            udflugt.addLedsager(this);
        }
    }

    public double getPrisUdlfugter(){
        double pris = 0;
        for (Udflugt udflugt : udflugter){
            pris += udflugt.getPris();
        }
        return pris;
    }
}
