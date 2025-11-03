import java.util.HashSet;

public class SetDaLarissa {


    void executaSet(){
        HashSet<String> conjunto = new HashSet<>();

        conjunto.add("Maçã");
        conjunto.add("Banana");
        conjunto.add("Laranja");
        conjunto.add("Pera");
        conjunto.add("Morango");
        conjunto.add("Manga");
        conjunto.add("Manga");

        for (String fruta: conjunto){
            System.out.println(fruta); 
        }

    }

    public static void main(String[]args){
        SetDaLarissa sl = new SetDaLarissa();
        sl.executaSet();
    }
}
