package MovieBooking;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    long id;
    public String name;
    public Theatre theatre;
    public List<Seat> seats = new ArrayList<>();
    public List<Show> shows = new ArrayList<>();


}
