
import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class QueueExpansion {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Event1"),
            new Event("Event2"),
            new Event("Event3")
        };

        int newCapacity = current.length * 2;

        Event[] expanded = growQueue(current, newCapacity);

        System.out.println("Original Queue:");
        System.out.println(Arrays.toString(current));

        System.out.println("Expanded Queue:");
        System.out.println(Arrays.toString(expanded));

        System.out.println("New Capacity: " + expanded.length);
    }
}


