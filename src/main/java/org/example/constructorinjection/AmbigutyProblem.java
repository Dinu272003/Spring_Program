package org.example.constructorinjection;

public class AmbigutyProblem {
    private int a;
    private int b;

    public AmbigutyProblem(int a, int b) {
        this.a = a;
        this.b = b;
        System.out.println("Int---Int");
    }

    public AmbigutyProblem(double a,double b){
        this.a=(int)a;
        this.b=(int)b;
        System.out.println("Double---Double");
    }

    public void add(){

        System.out.println("A vlaue is::"+this.a);
        System.out.println("B Value is::"+this.b);
        double add=a+b;
        System.out.println(add);
    }

    public void init(){
        System.out.println("Init Method...");
    }

    public void destroy(){
        System.out.println("Destroy Method....");
    }



}
