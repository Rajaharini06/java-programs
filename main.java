abstract class Animal{
    abstract void sound();
        
    }
    class dog extends Animal{
        void sound(){
            System.out.println("dog barks");
        }

    }
     public   class main{
    public static void main (String[]args){
        dog obj1= new dog();
        obj1.sound();
    }

}