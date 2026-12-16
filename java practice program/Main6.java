
class Institution {
    Institution() {
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
    }
}

class Department extends College {
    Department() {
        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
    }
}

public class Main6 {
    public static void main(String[] args) {

        Department d = new Department();

        // Cleanup in reverse order
        d.cleanup();
        System.out.println("Department Object Finished");
    }
}
