import java.util.ArrayList;
import java.util.List;

class MemoryStore {
    final List<Reservation> rows = new ArrayList<>();

    public void save(Reservation r){
        rows.add(r);
    }

    public int count() {return rows.size();}
}