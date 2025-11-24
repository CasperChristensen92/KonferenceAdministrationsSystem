package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class TilmeldingKonference {
    private int ID;
    private LocalDate ankomstDato;
    private LocalDate afrejseDato;
    private boolean erForedragsholder;
    private Deltager deltager;
    private Konferrence konferrence;
    private BookingHotel bookingHotel;
    private Ledsager ledsager;

    protected TilmeldingKonference(int ID, LocalDate ankomstDato, LocalDate afrejseDato, boolean erForedragsholder, Deltager deltager) {
        this.ID = ID;
        this.ankomstDato = ankomstDato;
        this.afrejseDato = afrejseDato;
        this.erForedragsholder = erForedragsholder;
        this.deltager = deltager;
    }

    public void setKonference(Konferrence konferrence) {
        if (konferrence!=null) {
            this.konferrence = konferrence;
            konferrence.addTilmelding(this);
        }
    }

    public BookingHotel createBookingHotel(boolean vælgDobbeltVærelse, Hotel hotel, ArrayList<HotelTilvalg> hotelTilvalgArrayList){
        BookingHotel bookingHotel = new BookingHotel(ankomstDato, afrejseDato, vælgDobbeltVærelse, hotel, hotelTilvalgArrayList);
        this.bookingHotel = bookingHotel;
        if (ledsager!=null){
            bookingHotel.setVælgDobbeltVærelse(true);
        }
        return bookingHotel;
    }

    public Ledsager createLedsager(String navn, ArrayList<Udflugt> udflugter){
        Ledsager ledsager = new Ledsager(navn,udflugter);
        this.ledsager=ledsager;
        if (bookingHotel != null){
            bookingHotel.setVælgDobbeltVærelse(true);
        }
        return ledsager;
    }

    public double getTilmeldingPris() {
        int antalDage = (int) ChronoUnit.DAYS.between(ankomstDato,afrejseDato);
        double pris = 0;
        if (!erForedragsholder)
        pris += konferrence.getPrisPerDag()*antalDage;
        pris += bookingHotel.getBookingPris();
        pris += ledsager.getPrisUdlfugter();
        return pris;
    }
}