public class LearningOperators{
    public static void main(String[] args){
        int a, b, c;
        a = 49;
        b = 31;
        c = 10;
        
        int add = a+c;
        int subtract = b-c;
        int multiply = a*c;
        int divide1 = a/c;
        int divide2 = b/c;
        System.out.println(add);
        System.out.println(subtract);
        System.out.println(multiply);
        System.out.println(divide1);
        System.out.println(divide2);
        
        int formula = c*(b-a);
        System.out.println(formula);
        
        String color, food;
        color = "blue";
        food = "pho";
        
        String newFood = color + " " + food;
        
        String favAnimal = "cat";
        
        System.out.println(favAnimal + " is eating " + newFood);
        
        String manyColors = "rainbow";
        double randomNumber = 6;
        
        String rainbow6 = manyColors + randomNumber;
        System.out.println(rainbow6);
    }
}