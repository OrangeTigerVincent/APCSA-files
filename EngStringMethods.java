public class EngStringMethods{
    public static void main(String[] args){
        String Question1 = "java";
        //Question 1:
        int len1 = Question1.length();
        System.out.println("Length:" + len1);
        char charFirst = Question1.charAt(0);
        String cut1 = Question1.substring(1, len1);
        System.out.println("Question 1: " + cut1+charFirst);
        
        //Question 2:
        String cut2 = Question1.substring(0, len1-1);
        char charLast = Question1.charAt(len1-1);
        System.out.println("Question 2: " + charLast + cut2);
        
        //Question 3:
        String cut3 = Question1.substring(1,len1-1);
        System.out.println("Question 3: " + charLast + cut3 + charFirst);
        //System.out.println(charLast+cut2);
        
        //Question 4:
        String cut4 = Question1.substring(len1-2, len1);
        System.out.println("Question 4: " + cut4 + cut4+ cut4);
        
        //Question 5:
        String cut5 = Question1.substring(len1/2-1, len1/2+1);
        System.out.println("Question 5: " + cut5);
        
        
        //Question 6:
        String cut6 = Question1.substring(0, len1-2);
        System.out.println("Question 6: " + cut4+cut6);
         
    }
}