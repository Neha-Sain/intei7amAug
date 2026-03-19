
package seleniumbasic;
public class ConstructorExample {
    static int a;
    static String b;


    public  ConstructorExample() {

        a = 5;
    }

    public  ConstructorExample(int m) {

    }

    public ConstructorExample(String b) {
        this.b = b; //it shared the local knowledge to global level

    }

    public static void main(String[] args) {
        ConstructorExample m = new ConstructorExample();
        ConstructorExample h = new ConstructorExample(b ="abcdfgh");
        System.out.println(a);
        System.out.println(b);
    }
}