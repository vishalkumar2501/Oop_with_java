package test;

interface Ride {
   void book();
   void cancel();
}

abstract class Pay {
   abstract void refund();
}

class Cab extends Pay implements Ride {
   public void book() {
      System.out.println("Cab booked 500 rs at 10:00AM with id CAB101");
   }
   public void cancel() {
      System.out.println("Ride cancelled");
   }
   void refund() {
      System.out.println("Refund 300 rs");
   }
}

public class interface_and_abs {
   public static void main(String[] args) {
      Cab c = new Cab();
      c.book();
      c.cancel();
      c.refund();
   }
}

