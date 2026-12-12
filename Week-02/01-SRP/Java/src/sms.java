import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

class Sms {
    final List<String> messages = new ArrayList<>();

    public void send(Reservation reservation) {
        String price = String.format(Locale.ROOT,"%d,%02d €",reservation.cents / 100,reservation.cents % 100);
        messages.add(reservation.student + ", " + reservation.course + " u konfirmua për " + price);
    }
}