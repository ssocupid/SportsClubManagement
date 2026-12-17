public class Athlete {
    private String name;
    private int age;
    private double height;

    public Athlete(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void displayInfo() {
        System.out.println("Athlete: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " cm");
    }
}