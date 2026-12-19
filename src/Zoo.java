public class Zoo {

    public static void main(String[] args)
    {
        Animal[] animals = {
                    new Lion("Leo", 120),
                    new Duck("Sunny", 2, 80),
                    new Penguin("Pip", 12, 70),
                    new Eagle("Sky", 5, 190),
                    new Dolphin("Coral", 150),
                    new Duck("Rio", 3, 95),

        };
        System.out.println("=== Feeding ===\n");
        int all=feedAll(animals);
        System.out.println("Total food:"+all+"g\n");

        int countSwimmable=0;
        int countFlyable=0;
        for(Animal animal:animals) {
            if(animal instanceof Swimmable)
                countSwimmable++;
            if(animal instanceof Flyable)
                countFlyable++;
        }
        Swimmable[] swimmers = new Swimmable[countSwimmable];
        Flyable[] flyers = new Flyable[countFlyable];
        int indexs=0;
        int indexf=0;
        for(Animal animal:animals) {
            if(animal instanceof Swimmable)
                swimmers[indexs++]=(Swimmable) animal;
            if(animal instanceof Flyable)
                flyers[indexf++]=(Flyable) animal;
        }

        System.out.println("=== Swimming ===\n");
        startSwimming(swimmers);

        System.out.println("\n=== Flying ===\n");
        startFlying(flyers);

    }
    public static int feedAll(Animal[] animals)
    {
        int sum=0;
        for (Animal animal:animals)
        {
            animal.feed();
            sum+=animal.dailyFoodGrams();
        }
        return sum;
    }
    public static void startSwimming(Swimmable[] swimmers)
    {
        for(Swimmable animal:swimmers)
        {
            animal.swim();
        }
    }
    public static void startFlying(Flyable[] flyers)
    {
        for(Flyable animal:flyers)
        {
            animal.fly();
        }
    }

//שאלות הבנה:
//1. המתודה מופיעה במחלקה animal וזה מחושב לפי המימוש של dailyFoodGrams() במחלקה פינגווין
//2.  זה רק מונע יצירת אובייקט וזה לא משנה אם יש במחלקה מתודות אבסטרקטיות.
//3. לא כי אין לanimal את fly. הצורה הבטוחה היא לבדוק עם instanceof Flyable ולעשות קאסטינג לFlyable ואז לקרוא לfly
//4. שגם פינגוין היה חייב להיות Flyable













}
