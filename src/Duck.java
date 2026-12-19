public class Duck extends Bird implements Flyable,Swimmable{
    public Duck(String name, int weightKg, int wingspanCm)
    {
        super(name,weightKg,wingspanCm);
    }
    @Override
    public void fly()
    {
        System.out.println(getName() + " flies low (" + getWingspanCm() + " cm)");
    }
    @Override
    public void swim()
    {
        System.out.println(getName() + " paddles on the water");
    }
}
