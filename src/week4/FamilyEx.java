package week4;

class GrandMother{
    void chubby(){
        System.out.println("chubbiness");
    }
}
class Mother extends GrandMother{

}
class Rakesh extends Mother{
    void chubby() {
        System.out.println("more chubbiness");
    }
}
public class FamilyEx {
    public static void main(String[] args) {
        Rakesh obj = new Rakesh();
        obj.chubby();
    }
}
