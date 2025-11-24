package model;

import java.util.ArrayList;

public class Hotel {
    private String navn;
    private double enkeltPrisPerNat;
    private double dobbeltPrisPerNat;
    private String adresse;
    private final ArrayList<HotelTilvalg> hotelTilvalgListe = new ArrayList<>();
    private final ArrayList<BookingHotel> bookingerHotel = new ArrayList<>();

    protected Hotel(String navn, double enkeltPrisPerNat,double dobbeltPrisPerNat, String adresse) {
        this.navn = navn;
        this.enkeltPrisPerNat = enkeltPrisPerNat;
        this.dobbeltPrisPerNat = dobbeltPrisPerNat;
        this.adresse = adresse;
    }

    public HotelTilvalg createHotelTilvalg(String beskrivelse, double pris){
        HotelTilvalg hotelTilvalg = new HotelTilvalg(beskrivelse,pris);
        hotelTilvalgListe.add(hotelTilvalg);
        return hotelTilvalg;
    }

    public void addHotelBooking(BookingHotel bookingHotel){
        if (!bookingerHotel.contains(bookingHotel)){
            bookingerHotel.add(bookingHotel);
        }
    }

    public ArrayList<HotelTilvalg> getHotelTilvalgListe() {
        return hotelTilvalgListe;
    }

    public double getEnkeltPrisPerNat() {
        return enkeltPrisPerNat;
    }

    public double getDobbeltPrisPerNat() {
        return dobbeltPrisPerNat;
    }
}
