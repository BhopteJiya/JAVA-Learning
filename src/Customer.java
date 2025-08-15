import java.io.Serializable;

public class Customer implements Serializable {
    private String name;
    private String cid;
    public Customer(String a,String b){
        name=a;
        cid=b;
    }
    public String StringToString(){
        return"customer name= "+name+"id= "+cid;
    }
}
