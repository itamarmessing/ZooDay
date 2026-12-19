public class Dolphin extends Animal implements Swimmable{

    public Dolphin(String name, int weightKg)
    {
        super(name,weightKg);
    }


    @Override
    public  int dailyFoodGrams(){
        return 60*getWeightKg();
    }
    @Override
    public void swim()
    {
        System.out.println(getName() + " dives underwater");
    }

}
