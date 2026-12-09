import java.io.*; // * > kütüphanede olan her şeyi getir demek.

class For1 {  // main hangi sınıfın içindeyse o sınıfın adı dosya adı ile aynı olmak zorunda.
    public static void main(String[] args) { // ana metodtur ve çağrıldığı zaman program buradan başlar.
                                             // static > main çalışmaya başladığı zaman hafızada gitmeden dur.
                                             // void > bittiğinde herhangi bir değerin geriye dönmemesi. dönmesini istersek "hangi tip veri tipi döndürecekse onu yazıyorsun"
                                             //her biri string olan istediğin sayıda karakter gönderebiliyorsun  
        int sayac = 1;  
        for (; sayac <= 3; sayac++){
            System.out.println("Dongunun " + sayac + ". Tekrari");
            
        }
        System.out.println("Dongu Bitti.");
    }
}

//ödev
//döngüyü sonsuzdan çıkar
//sayac değişkenini forda tanımlamadan başka şekilde tanımla, bir komut daha yaz.