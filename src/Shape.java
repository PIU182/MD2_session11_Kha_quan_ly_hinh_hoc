public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    protected Shape() {
    }

    abstract double getArea();
    abstract double getPerimeter();
    void displayInfo() {
        System.out.println("Name: " + name);
    }
}
