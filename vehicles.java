abstract class vehicles{
    abstract void bike();
    
}
class bike extends vehicles{
    void bike();{
        System.out.println("bike starts");
    }
    class main{
        public static void main (String[]args) {
          bike c = new bike();
        c.bike();
      }
    }
}