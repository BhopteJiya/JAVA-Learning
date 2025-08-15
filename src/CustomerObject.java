import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class CustomerObject {
    public static void main(String[] args) {
        try{
            FileOutputStream fos=new FileOutputStream("cust info.ser");
            ObjectOutputStream oos=new ObjectOutputStream(fos);
            Customer c1= new Customer("ram","432");
            Customer c2= new Customer("jiya","123");
            oos.writeObject(c1);
            oos.writeObject(c2);
            System.out.println("data saved");
            oos.close();
            fos.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
