package controller;

import model.*;
import storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    public static Konferrence createKonferrence(String navn, int ID, LocalDate startDato, LocalDate slutDato, String sted, double prisPerDag) {
        Konferrence konferrence = new Konferrence(navn, ID, startDato, slutDato, sted, prisPerDag);
        Storage.addKonferrence(konferrence);
        return konferrence;
    }
    public static Hotel createHotel(Konferrence konferrence, String navn, double enkeltPrisPerNat,double dobbeltPrisPerNat, String adresse){
        return konferrence.createHotel(navn, enkeltPrisPerNat,dobbeltPrisPerNat,adresse);
    }

    public static Udflugt createUdflugt(Konferrence konferrence,String navn, LocalDate dato, double pris, boolean forplejning, String sted){
        return konferrence.createUdflugt(navn, dato, pris, forplejning, sted);
    }

    public static HotelTilvalg createHotelTilvalg(Hotel hotel, String beskrivelse, double pris){
        return hotel.createHotelTilvalg(beskrivelse, pris);
    }
    public static Deltager createDeltager(String navn, String adresse, String by, String telefonNummer, String firmaNavn){
        Deltager deltager = new Deltager(navn, adresse, by, telefonNummer, firmaNavn);
        Storage.addDeltager(deltager);
        return deltager;
    }

    public static TilmeldingKonference createTilmeldingKonference(Deltager deltager,int ID, LocalDate ankomstDato, LocalDate afrejseDato, boolean erForedragsholder){
        return deltager.createTilmelding(ID, ankomstDato, afrejseDato, erForedragsholder);
    }
    public static BookingHotel createBookingHotel(TilmeldingKonference tilmeldingKonference, boolean vælgDobbeltVærelse, Hotel hotel, ArrayList<HotelTilvalg> hotelTilvalgArrayList){
        return tilmeldingKonference.createBookingHotel(vælgDobbeltVærelse, hotel,hotelTilvalgArrayList);
    }
    public static Ledsager createLedsager(TilmeldingKonference tilmeldingKonference,String navn, ArrayList<Udflugt> udflugter){
        return tilmeldingKonference.createLedsager(navn, udflugter);
    }

}
