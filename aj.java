import java.util.Arrays;
import java.util.Scanner;




public class aj
{
    public static void main(String[] arg)
    {
        // This is Out First Program :
        System.out.println("Hello World");


        // Variables 
        String name = "Anik" ;
        System.out.println(name);
        int age = 15;
        System.out.println(age);

        // byte - 1 [-128 to 127]
        // short - 2
        // int - 4
        // long - 8
        // float - 4
        // double - 8
        // char - 2 
        // boolean - 1 


        // Primitive Types: 

        byte age1 = 30;
        int phone = 01234567;
        long phone2 = 1234567890123456789L;   // We have to declare it nor it consider it as int
        float pi = 3.14F;                     // Same here we use F for Float
        char letter = 'a';
        boolean gender = true;
        
        // Non Primitive Types:   Dont have fixed Size 
        String name1 = "Anik";
        System.out.println(name1);
        System.out.println(name1.length());




        // String 
        // 1. Concatenate :
        String Name1 = "Anik";
        String Name2 = "Zadid";
        String Name3 = Name1 + Name2;
        System.out.println(Name3);

        // 2. CharAt
        Name1 = "Anik";
        System.out.println(Name1.charAt(2));   // check the char in that index .. Java is also 0 based language

        // 3. Length
        Name1 = "Anik";
        System.out.println(Name1.length());

        // 4. Replace 
        Name1 = "Anik";
        String Name4 = Name1.replace('A', 'Z');
        System.out.println(Name4);
        System.out.println(Name1);    // Didnt changed in the original string only in the temp one 


        // 5. Substring
        Name1 = "Anik is a good boy";
        System.out.println(Name1.substring(0 , 8));




        // Array 
        int[] marks = new int[5];
        marks[0] = 65;
        marks[1] = 72;
        marks[2] = 89;
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);


        int[] money = new int[3];
        money[0] = 99;
        money[1] = 124;
        money[2] = 94;
        // length 
        System.out.println(money.length);
        // Sort
        Arrays.sort(money);   // to ensure this we need to import a package 
                              // import java.util.Arrays;
        System.out.println(money[0]);
        System.out.println(money[1]);
        System.out.println(money[2]);

        int[] horse = {2 , 3 , 6 , 8 , 9};
        System.out.println(horse[4]);

        // To make a 2D array we use
        int[][] Final_marks = {{97 , 87 , 85} , {100 , 76 , 89}};
        System.out.println(Final_marks[0][1]);
        



        // Casting 
        int p = 100;
        int tp = p + (int)18.0;
        System.out.println(tp);

        // Final or Constants value
        final float PI = 3.1415F;
        System.out.println(PI);


        // Operators
        // Math Operators + - * / % 
        // Assignment Operators 


        // Math Class
        // Math Function 
        // Max 
        System.out.println(Math.max(3, 6));
        
        // Random 
        System.out.println(Math.random());     // returna a random value from 0.0 to 1.0 
        



        // Input *****

        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();          // This is for Int input
        System.out.println(key);

        // For Float 
        Scanner sg = new Scanner(System.in);
        float Pii = sg.nextFloat();
        System.out.println(Pii);



        // For String 
        String name4 = sc.next();
        System.out.println(name4);    // It skips the string after a space
        // to take whole line 
        String name6 = sc.nextLine();
        System.out.println(name6);



        // Comparison Operators
        // == , != , < , > , <= , >= 


        // Conditional Statements
        boolean isSunUp = true;
        if(isSunUp == true) 
        {
            System.out.println("day");
        }
        else System.out.println("night");


        // Logical Operators 
        // && || ! 


        Scanner sa = new Scanner(System.in);
        int n = sa.nextInt();
        if(n > 10)
            System.out.println("Greater than 10");
        else System.out.println("Less than 10"); 


        // Loops 
        for(int i = 0 ; i < 5 ; i++)
            System.out.println("hi");



        // Break & Continue 
        // Use in Loops 

        
    }
}