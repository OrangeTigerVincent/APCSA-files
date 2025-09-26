import javax.swing.JOptionPane;

public class EngProj1{
    public static void main(String[] args){
        
        //part 1
        int int1 = 15;
        int int2 = 2;
        int intSum = 17;
        
        int int3 = 51;
        double decimal1 = 21.32;
        double decimal2 = 5;
        double decimal3 = 3.9;
        double quotient = decimal2/decimal3;
        
        int int4 = 2;
        int int5 = 3;
        double decimal4 = 4;
        double multiply = int4*int5*decimal4;
        
        String forest = "forest";
        String hills = "hills";
        String highSchool = forest+hills;
        
        System.out.println("\"\\/\\/hat\"\n\"up?\"");
        
        int var1 = 5;
        int var2 = 2;
        int var3 = 3;
        int formula = var1*(var2+var3);
        System.out.println(var1 + "(" + var2+ " + " + var3 + ") = " + formula);
        
        //part2
        
        String userResponse = JOptionPane.showInputDialog("Enter an operation followed by a list of numbers separated by commas");
        System.out.println(userResponse);
        String[] splitParts = userResponse.split(","); //returns String[] in an arry without ","

        char operation = userResponse.charAt(0);
        String operationString = "" + operation; //convert char-->String
        System.out.println("operationString: " + operationString);
        double result = 0; //for  addition
        if(operationString.equals("*")){ //for multiplication
            result = 1;
        }
        else if(operationString.equals("-")||operationString.equals("/")){ //for subtraction or division
            result=Integer.parseInt(splitParts[1]);
        }
        
        
        for(int i = 1; splitParts.length > i; i++){ //+,5,6,7,8
            double numConvert = Integer.parseInt(splitParts[i]);  //change the string of number to int
            System.out.println("numConvert: " + numConvert);
            if(operationString.equals("+")){ //result needs to stay as 0 for adding numbers
                result+=numConvert; //result keeps turning into a new value until the for loop stops: 5>1 -> 0+5, 5>2 ->5+6, 5>3 -> 11+7, 5>4->18+8, 5>5
            }
            else if(operationString.equals("*")){ //multiply by 1
                //result=1;
                result*=numConvert;
            }
            else if(operationString.equals("/")){ //divide by the first number 
                //result=Integer.parseInt(splitParts[1]);
                if(i>1){ //so it doesn't divide itself(skips this line)
                result/=numConvert;
                }
                //double quotientInput = result/=numConvert;
                //System.out.println("quotient: " + quotientInput);
            }
            else if(operationString.equals("-")){ //subtract by the first number
                //result=Integer.parseInt(splitParts[1]);
                if(i>1){ //so it doesn't divide itself(skips this line)
                result-=numConvert;
                }
            }
        }
        System.out.println(result);

    }
}