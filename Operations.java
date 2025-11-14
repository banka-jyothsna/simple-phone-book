import java.util.ArrayList;
import java.util.List;

class contacts{
    String name;
    String type;
    String num;
    contacts(String name,String type,String num){
        this.name=name;
        this.type=type;
        this.num=num;
    }

}
public class Operations {
    List<contacts> al=new ArrayList<>();
    public void Addcontact(String name, String type, String num) {
          contacts c=new contacts(name,type,num);
          al.add(c);
    }

    public void searchcontact(String name) {
        boolean isfound=false;
        for(contacts c:al){
            if(c.name.equalsIgnoreCase(name)){
                System.out.println(c.name+" "+c.type+" "+c.num);
                isfound=true;
                break;
            }
        }
        if(!isfound)
            System.out.println(name + " not found ");
    }

    public void deletecontact(String name) {
        boolean isfound=false;
        for(contacts c:al){
            if(c.name.equalsIgnoreCase(name)){
               al.remove(c);
                isfound=true;
                break;
            }
        }
        if(!isfound)
            System.out.println(name + " not found ");
    }

    public void displaycontacts() {
        for (contacts c:al){
            System.out.println(c.name+" "+c.type+" "+c.num);
        }
    }
}
