package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class BookingHotel {
    private final LocalDate ankomstDato;
    private final LocalDate afrejseDato;
    private boolean vælgDobbeltVærelse;
    private final Hotel hotel;
    private final ArrayList<HotelTilvalg> hotelTilvalgValgte = new ArrayList<>();

    protected BookingHotel(LocalDate ankomstDato, LocalDate afrejseDato, boolean vælgDobbeltVærelse, Hotel hotel,ArrayList<HotelTilvalg> hotelTilvalgValgte) {
        this.ankomstDato = ankomstDato;
        this.afrejseDato = afrejseDato;
        this.vælgDobbeltVærelse = vælgDobbeltVærelse;
        this.hotel = hotel;
        this.hotelTilvalgValgte.addAll(hotelTilvalgValgte);
        hotel.addHotelBooking(this);
    }

    public void addHotelTilvalg(HotelTilvalg hotelTilvalg){
        if (hotel.getHotelTilvalgListe().contains(hotelTilvalg)){
            hotelTilvalgValgte.add(hotelTilvalg);
        }
    }

    public double getBookingPris(){
        int antalDage = (int) ChronoUnit.DAYS.between(ankomstDato,afrejseDato);
        double pris = 0;
        if (vælgDobbeltVærelse) pris += hotel.getDobbeltPrisPerNat()*antalDage;
        else pris += hotel.getEnkeltPrisPerNat()*antalDage;
        for (HotelTilvalg hotelTilvalg : hotelTilvalgValgte){
            pris+=hotelTilvalg.getPris();
        }
        return pris;
    }

    public void setVælgDobbeltVærelse(boolean vælgDobbeltVærelse) {
        this.vælgDobbeltVærelse = vælgDobbeltVærelse;
    }
}
