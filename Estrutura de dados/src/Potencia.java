public class Potencia {
     public static int pot(int base, int exp){
         if ( exp ==0)
             return 1;
         return base * pot(base, exp -1);
     }

     public static void main(String[] args){
         int x = 2;
         int y = 5;
         int resp = pot(x, y);
         System.out.println("Potencia igual a: " + resp);
     }
    }

