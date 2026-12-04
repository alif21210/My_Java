public class Triangle extends Shape{
    private double a,b,c;

    public Triangle(String name, double a,double b, double c){
        super(name);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double area(){
        return 2.2;
    }

    public double perimeter(){
        return 3.3;
    }

}