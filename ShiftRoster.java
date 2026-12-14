
import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Worker", "Staff"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        list.set(1, "ADMIN");

        System.out.println(Arrays.toString(roster));

        try {
            list.add("Worker");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements");
        }
    }
}
