package seleniumbasic;

public class ThisExample {
    int a= 100;
    public static void main(String[] args) {
ThisExample h = new ThisExample();//technically for non-static we need to create an object.
    h.m1();    //if we are in sameclass "ThisExample" still we need to call "m1" method in main method because it is a non-static method.
    }
    public void m1(){
        int a =10;
        System.out.println(a);// output is 10 because it give preference to the local variable
       System.out.println(this.a);// This refers to current class. By using this.varable give output by considering global variable and output will be 100
    }
}
