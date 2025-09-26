public class EngMyInfo{
    public static void main(String []args){
        String firstName;
        String lastName;
        int age;
        String hobby;
        int gpa;
        boolean likeAnime;
        
        firstName = "Vincent";
        lastName = "Eng";
        age = 16;
        hobby = "Playing piano";
        gpa = -4;
        likeAnime = true;
        
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(age);
        System.out.println(hobby);
        System.out.println(gpa);
        System.out.println(likeAnime);
        
        float number = 3.8f;
        System.out.println(number);
        
        String numM = "14";
String numN = "32";

int numO = 4;
int numP = 5;

double numQ = 3;
double numR = 2;

int totalA = numO - numP;
System.out.println(totalA); //-1

double totalB = numQ + numP*2;
System.out.println(totalB); //13.0

String totalC = numR + numP + numN;
System.out.println(totalC); //Lossy error - cannot convert int to double
    }
}