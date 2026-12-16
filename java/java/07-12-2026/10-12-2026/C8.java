
import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }
}

public class C8 {

    static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = new Event[3];

        current[0] = new Event("Event1");
        current[1] = new Event("Event2");
        current[2] = new Event("Event3");

        Event[] result = growQueue(current, 5);

        for (Event e : result) {
            System.out.println(e == null ? "null" : e.name);
        }
    }
}
