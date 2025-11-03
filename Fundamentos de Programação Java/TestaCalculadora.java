public class TestaCalculadora {

    public static void main(String[]args){

            Calculadora calc = new Calculadora();
            Integer resultado = calc.somar(10,5);
            System.out.println("Resultado da soma: "+resultado);
            System.out.println("Resultado da subtração: "+calc.sub(156,16));
            System.out.println("Resultado da multiplicação: "+calc.mult(45,6));
            System.out.println("Resultado da divisão: "+ calc.div(50.0,2.0));

            Integer v1= 10;
            Integer v2 = 2;
            
            Boolean res = calc.valida(v1, v2);
            System.out.println("Resultado do modulo de "+ v1 + " por " + v2 + " foi " + res);
            

   
        }
    
}
