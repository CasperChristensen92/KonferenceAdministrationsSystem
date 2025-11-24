package storage;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Deltager;
import model.Konferrence;

public class Storage {
    private static final ObservableList<Konferrence> konferrencer = FXCollections.observableArrayList();
    private static final ObservableList<Deltager> deltagere = FXCollections.observableArrayList();

    public static void addKonferrence(Konferrence konferrence) {
        if (!konferrencer.contains(konferrence)) {
            konferrencer.add(konferrence);
        }
    }
    public static void addDeltager(Deltager deltager){
        if (!deltagere.contains(deltager)){
            deltagere.add(deltager);
        }
    }

    public static ObservableList<Deltager> getDeltagere() {
        return deltagere;
    }

    public static ObservableList<Konferrence> getKonferrencer() {
        return konferrencer;
    }
}
