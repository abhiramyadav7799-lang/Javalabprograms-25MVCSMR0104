package week4;

class AkshayDad {
    int height() {
        return 510;
    }

}

class Akshay extends AkshayDad {
    @Override
    int height() {
        return 6;
    }
}

public class inhertanceEx {
    static void main(String[] args) {

        Akshay obj = new Akshay();
        System.out.println(obj.height());


    }
}
/*
Inheritance
acquiring properities &methods from 1 class to another class

total 5

single
multi level
Hierechial

java doesnt support Multiple &Hybrid
 */
