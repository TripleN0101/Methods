/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package methods;

/**
 *
 * @author nsind
 */
public class Methods {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //No method used
        System.out.println("Happy birthday to you!");
        System.out.println("Happy birthday dear you!");
        System.out.println("You are x years old");
        System.out.println("Happy birthday to you\n");
        
        //method = a block od reusable code that is executed when called()

        String name="Bro";
        int age=25;
        
        happyBirthday(name,age);
        
        double result=square(3);
        System.out.println(result);
        System.out.println(cube(3));
        
        String fullName= getFullName("Spongebob","Squarepants");
        System.out.println(fullName);
        int Age=21;
        if(ageCheck(Age)){
            System.out.println("You may sign up!");
        }else{
            System.out.println("You must be 18 to sign up");
        }
    }
    static void happyBirthday(String name,int age){
        System.out.println("Happy birthday to you!");
        System.out.printf("Happy birthday dear %s\n",name);
        System.out.printf("You are %d years old\n",age);
        System.out.println("Happy birthday to you\n");
    }
    static double square(double number){
        return number*number;
    }
    static double cube(double number){
        return number*number*number;
    }
    static String getFullName(String first,String last){
        return first+" "+last;
    }
    static boolean ageCheck(int age){
        if(age >= 18){
            return true;
        }else{
            return false;
        }
    }
}
