public class Tabuada {

    public void calcularTabuada(){

        Integer num = 7;
        for (int i=0; i<10; i++){
           
           System.out.println(num + "x" + i + "=" + (i*num));
        }
    }

    public static void main(String[]args){

        Tabuada tabuada = new Tabuada();
        tabuada.calcularTabuada();
               
    }
    
}
