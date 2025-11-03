import java.util.HashMap;

public class MeuMap {

    public void executeMap(){
        HashMap<String, Integer> mapa = new HashMap<>();

        mapa.put("Maçã",10);
        mapa.put("Morango",50);
        mapa.put("Banana", 15);
        mapa.put("Laranja", 46);
        mapa.put("Manga",2);
        mapa.put("Manga",10);
        Integer valor = mapa.get("Laranja");
        System.out.println("Valor da laranja: "+valor);

        for (String chave: mapa.keySet()){
            System.out.println("Fruta "+ chave +" - Quantidade: " + mapa.get(chave));
        }
    }

    public static void main (String[]ags){

        MeuMap mp = new MeuMap();
        mp.executeMap();
    
    }
    
}
