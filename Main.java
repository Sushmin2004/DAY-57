class Calculator{
    protected int a = 10;
    protected int b = 2;

    public int add(int n1,int n2){
        return n1 + n2;
    }

    public int sub(int n1,int n2){
        return n1 - n2;
    }
}

class Advance extends Calculator{
    public int mul(int n1,int n2){
        return n1 * n2;
    }

     public int div(int n1,int n2){
        return n1 / n2;
    }
}

class Scentific extends Advance{
    public int add(int n1,int n2){
        return n1 + n2 + 1;
    }

    public double pow(){
        return Math.pow(a, b);
    }
}


public class Main {
    public static void main(String[] args) {
        Scentific obj = new Scentific();
        int add = obj.add(3, 4);
        int sub = obj.sub(32, 24);
        int mul = obj.mul(13, 4);
        int div = obj.div(33, 14);
        double pow = obj.pow();

        System.out.println(add);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(pow);
    }
}
