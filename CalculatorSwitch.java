/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject8;
import java.util.Scanner;
public class NewClass9 {
    public static void main (String []args){
    Scanner input = new Scanner (System.in);
     int num1,num2,choice;
    System.out.println("enter your choice");
    System.out.println("1.addition");
    System.out.println("2.Multiplication");
    System.out.println("3.Square of positive number");
    choice = input.nextInt();
    switch(choice)
    {
        case 1:
             System.out.println("enter two numbers");
             num1 = input.nextInt();
             num2 = input.nextInt();
             System.out.println(num1+num2);
             break;
    case 2:
             System.out.println("enter two num");
             num1 = input.nextInt();
             num2 = input.nextInt();
             System.out.println(num1*num2);
             break;
    case 3:
             System.out.println("enter a positive number to get the squre");
             num1 = input.nextInt();
             if(num1>0){
             System.out.println(num1*num1);}
             else {
             System.out.println("number must be positive");}
             break;         
    default :
             System.out.println("Invaild input");
    }
    }
}
    
    
    
    
    
    
    

