package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Deltager {
    private String navn;
    private String adresse;
    private String by;
    private String telefonNummer;
    private String firmaNavn;
    private final ArrayList<TilmeldingKonference> tilmeldinger = new ArrayList<>();

    public Deltager(String navn, String adresse, String by, String telefonNummer, String firmaNavn) {
        this.navn = navn;
        this.adresse = adresse;
        this.by = by;
        this.telefonNummer = telefonNummer;
        this.firmaNavn = firmaNavn;
    }

    public TilmeldingKonference createTilmelding(int ID, LocalDate ankomstDato, LocalDate afrejseDato, boolean erForedragsholder){
        TilmeldingKonference tilmeldingKonference = new TilmeldingKonference(ID, ankomstDato, afrejseDato, erForedragsholder, this);
        tilmeldinger.add(tilmeldingKonference);
        return tilmeldingKonference;
    }

    public double getSamletPris(){
        double pris = 0;
        for (TilmeldingKonference tilmeldingKonference : tilmeldinger){
            pris += tilmeldingKonference.getTilmeldingPris();
        }
        return pris;
    }
}
