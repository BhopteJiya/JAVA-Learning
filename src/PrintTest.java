public class PrintTest {
    private String a;
    private int b;
    private double c;

    public void setA(String a){
        this.a=a;
    }
    public void setB(int b){
        this.b=b;
    }
    public void setC(double c){
           this.c=c;
    }
    public String getA(){
        return a;
    }
    public int getB(){
        return b;
    }
    public double getC(){
        return c;
    }

    public String toString() {
        return"a "+a+"\n b "+b+"\n c "+c;
    }
}
