public class Calculadora {

    public Integer somar(Integer x, Integer y){
        return x + y;
    }

    public Integer sub(Integer a, Integer b){
        return a-b;
    }

    public Integer mult(Integer x1, Integer x2){
        return x1*x2;
    }

    public Double div(Double n1, Double n2){
        return n1/n2;
    }

    public Integer mod(Integer l1, Integer l2){
        return l1%l2;
    }

    //se o resto da divisão for 0 é divisivel, senao nao e

    public Boolean valida(Integer v1, Integer v2){
        if (v1%v2 ==0){
            return true;
        }
        
        else{
            return false;
        }
        

    }

}
