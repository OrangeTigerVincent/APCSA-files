/*
The purpose of this file is to go over/practice the String methods
The following is a partial list of methods defined in the String class:
Methods of the String class
1) public int length()
2) public int indexOf(String anotherString)
3) public char charAt (int index)
4) public String substring(int beginIndex)
5) public String substring(int beginIndex, int endIndex)
There are 2 more methods that you need to know but we will go over them
in the future.
*/
public class LearningStrings
{
public static void main(String[] args)
{
    //we will test the String methods on the given String variables below...
    String movie = "K-pop demon hunters";
    String str1 = new String("Hello");
    String str2 = "Please Help!!!";
    
    //-----------------------------------------
    

    /*
    1) public int length()
    returnType: returns a whole number
    methodName: length
    parameters: none
    Explanation: because it is empty parenthesis
    */
    //Write code that calls the length() method
    //Length is the only time we start counting by 1
    int len1 = movie.length();
    System.out.println("The length of " + movie + " is " + len1);
    int len2 = str1.length();
    int len3 = str2.length();
    System.out.println("The length of " + str1 + " is " + len2);
    System.out.println("The length of " + str2 + " is " + len3);
    //-----------------------------------------
    /*
    2) public int indexOf(String anotherString)
    returnType: int
    methodName: indexOf
    parameters: String anotherString
    Explanation: What is the index of - or where is - 
    */
    //Write code that calls the indexOf() method
    int index1 = movie.indexOf("K"); 
    System.out.println("The position/index of K is " + index1);
    int index2 = movie.indexOf("!");
    System.out.println("The position/index of ! in " + movie + " is " + index2);
    
    //if you want the index of another letter, then you have to use substring-->index
    //-----------------------------------------
    /*
    3) public char charAt (int index)
    returnType: char
    methodName: charAt
    parameters: int index
    Explanation: finds the character at the index of a String
    */
    //Write code that calls the charAt() method
    
    char c1 = movie.charAt(1);
    System.out.println("The character at position 1 of " + movie + " is " + c1);
    
    char c2 = movie.charAt(10);
    System.out.println("The chracter at position 10 of " + movie + " is " + c2);
    
    //char c3 = movie.charAt(100);
    //System.out.println("The character at position 100 of " +movie + " is " + c3);

    //-----------------------------------------
    /*
    4) public String substring(int beginIndex)
    returnType: String
    methodName: substring
    parameters: int beginIndex
    Explanation: Creating a String from a contain portion of String
    */
    //Write code that calls the substring(int) method
    String s1 = movie.substring(0);
    System.out.println("The substring starting index 0 in " + movie + " is " + s1);
    String testing = movie.substring(19); //the only exception is that it can only take the length of the string
    System.out.println("Substring of kpop starting index 19: " + testing); //"" empty string
    
    //-----------------------------------------
    /*
    5) public String substring(int beginIndex, int endIndex)
    returnType: String
    methodName: substring
    parameters: int beginIndex, int endIndex
    Explanation: Substring starts fro mthe beginIndex and ends right before endIndex
    */
    //Write code that calls the substring(int,int) method
    String s2 = movie.substring(6,12);
    System.out.println("The substring starting at 6 and ending before 12 is " + s2);
    
    String s3 = movie.substring(12, 19);
    System.out.println("The substring starting at 12 and ending a chracter before 19 is " + s3);
    
    //Please Help!
    int index6 = str2.indexOf("H");
    int index7 = str2.indexOf("!");
    String s4 = str2.substring(index6, index7+1);
    System.out.println(s4);
    
    String s5 = str2.substring(str2.indexOf("H"), str2.indexOf("!") + 1);
    

    

    }
}