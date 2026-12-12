import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    private final Pricing pricing = new Pricing();
    private final MemoryStore store = new MemoryStore();
    private final Sms sms = new Sms();

    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = new ArrayList<>();

    public ReservationService(Course course) {
        this.course = course;
    }

    public String reserve(Student s) {
        if (course.seats <= 0) return "FULL";
        int total = pricing.calculate(course, s);
        charges.add(total);
        course.seats--;

        Reservation reservation = new Reservation(s.name, course.title, total);
        store.save(reservation);
        sms.send(reservation);

        rows.clear();
        rows.addAll(store.rows);
        messages.clear();
        messages.addAll(sms.messages);
        return "CONFIRMED";
    }
}
