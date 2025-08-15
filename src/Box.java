public class Box {
    private int length;
    private int breadth;
    private int height;
public Box(){
    length =10;
    breadth =20;
    height =30;

}
    public Box(int l,int b){
        length =l;
        breadth =b;
        height =30;

    }
    public Box(Box x){
        length =x.length;
        breadth =x.breadth;
        height =x.height;

    }
    public Box(int l,int b,int h){
        length =l;
        breadth =b;
        height =h;
    }
    public Box(int b){
        length =15;
        breadth =b;
        height =60;

    }
    public int volume(){
        return length*breadth*height;
    }

    public String toString() {
        return "length"+length+"\n breadth"+breadth+"\n height"+height;
    }
}
