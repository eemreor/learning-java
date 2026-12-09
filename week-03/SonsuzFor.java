import java.io.*;
import java.lang.*;

class SonsuzFor {
    public static void main(String[] args) {
        for (int sayac = 1; sayac <= 5; sayac ++){  //sayacı sonsuzdan sonluya çevirdik sonsuz olması için "sayac = 0; sayac >= 0"
            System.out.println("Tekrarin " + sayac + ". adimi");

            try {Thread.sleep(200); }  // çıktılar arası 200 milisaniye boşluk koyar
            catch(InterruptedException e)
                {e.printStackTrace();   }
        }
    }
}