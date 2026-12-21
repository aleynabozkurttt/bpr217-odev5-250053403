import depo.*;
import servis.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("BPR217 Ödev 5 | Aleyna Bozkurt | 250053403");

        Kitaplik k = new Kitaplik();
        KitapDeposu d = new CsvKitapDeposu();

        k.kitaplar = d.kitaplariYukle();
        k.kitaplar.forEach(System.out::println);
        d.kitaplariKaydet(k.kitaplar);
    }
}
