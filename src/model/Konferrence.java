package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Konferrence {
private String navn;
private int ID;
private LocalDate startDato;
private LocalDate slutDato;
private String sted;
private double prisPerDag;
private final ArrayList<Hotel> hoteller = new ArrayList<>();
private final ArrayList<Udflugt> udflugter = new ArrayList<>();
private final ArrayList<TilmeldingKonference> tilmeldinger = new ArrayList<>();

    public Konferrence(String navn, int ID, LocalDate startDato, LocalDate slutDato, String sted, double prisPerDag) {
        this.navn = navn;
        this.ID = ID;
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.sted = sted;
        this.prisPerDag = prisPerDag;
    }

    public void addTilmelding(TilmeldingKonference tilmeldingKonference){
        if (!tilmeldinger.contains(tilmeldingKonference)){
            tilmeldinger.add(tilmeldingKonference);
            tilmeldingKonference.setKonference(this);
        }
    }

    public Hotel createHotel(String navn, double enkeltprisPerNat, double dobbeltPrisPerNat,  String adresse){
        Hotel hotel = new Hotel(navn, enkeltprisPerNat, dobbeltPrisPerNat, adresse);
        hoteller.add(hotel);
        return hotel;
    }

    public Udflugt createUdflugt(String navn, LocalDate dato, double pris, boolean forplejning, String sted){
        Udflugt udflugt = new Udflugt(navn, dato, pris, forplejning, sted);
        udflugter.add(udflugt);
        return udflugt;
    }

    public ArrayList<Udflugt> getUdflugter() {
        return udflugter;
    }

    public double getPrisPerDag() {
        return prisPerDag;
    }
}
