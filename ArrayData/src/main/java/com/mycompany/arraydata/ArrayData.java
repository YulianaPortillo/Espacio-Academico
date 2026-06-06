/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraydata;
import java.util.ArrayList;
import java.util.Scanner;
        

/**
 *
 * @author jhona
 */

public class ArrayData {
    public static void mainMenu(){
     System.out.println("::: WELCOME MAIN MENU :::");
     System.out.println(""
             + "[1]. Create/register new users\n"
             + "[2]. Lister user\n"
             + "[3]. Search user\n"
             + "[4]. Update user\n"
             + "[5]. Delet user\n"
             + "[6]. Exit\n"
             + "::: Press an option:");
    }
    
    public static void main(String[] args) {
        
       
        Scanner scanner = new Scanner(System.in);
        ArrayList <String> firstName = new ArrayList<>();
        ArrayList <String> lastName = new ArrayList<>();
        ArrayList <String> emails = new ArrayList<>();
        ArrayList <Integer> ages = new ArrayList<>();
        ArrayList <Integer> identifications = new ArrayList<>();
        
                
        String first_name , last_name , email , key , res;
        
        int  age , opt , identification , id=0 , i=0;
        boolean menu_status = true;
        while(menu_status){
            mainMenu(); 
            
            opt = scanner.nextInt(); 
            scanner.nextLine();
        
            switch(opt){
                case 1:
                    System.out.println("::: REGISTER NEW USERS :::");
                    System.out.println("User N°: " + (firstName.size()+1));
                
                    System.out.println("First name");
                    first_name = scanner.nextLine();
                    firstName.add(first_name);
        
                    System.out.println("last name");
                    last_name = scanner.nextLine();
                    lastName.add(last_name);
        
                    System.out.println("email");
                    email = scanner.nextLine();
                    emails.add(email);
        
                    System.out.println("age");
                    age = scanner.nextInt();
                    ages.add(age);
                    scanner.nextLine();
                
                    System.out.println("identification");
                    identification = scanner.nextInt();
                    identifications.add(identification);
                    scanner.nextLine();
                
                    System.out.println("\n user has been registered successfully!!!");
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                
                    break;
                
                case 2:
                    System.out.println("Total users: " + firstName.size());
                    if(firstName.size() == 0){
                        System.out.println("no users!!!");
                    }else{
                        for(int j = 0; j<= firstName.size(); j+=1){
                        System.out.println("users " + (j+1) +
                           ": " + firstName.get(j) + 
                           " | " + lastName.get(j) + 
                           " | " + emails.get(j) + 
                           " | " + ages.get(j) +
                           " | " + identifications.get(j) );
                        
                        }
                    }
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                    break;
                
                case 3:
                    System.out.println("to search for a registered user, enter their identification number: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    
                    for( i = 0 ; i < firstName.size(); i+=1){
                        
                        if(id == identifications.get(i)){
                            System.out.println("the user exists \n"
                                    + firstName.get(i) + " " + lastName.get(i)
                                     + " " + emails.get(i) + " " + identifications.get(i));
                        }else{
                           System.out.println("The user does not exist.");
                        }
                    }
                            
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                    break;
                 
                case 4:
                    
                    
                    for(i = 0 ; i< firstName.size(); i+=1){
                        System.out.println("Enter the user identification number you want to log in");
                        id = scanner.nextInt();
                    
                       if(id == identifications.get(i)){
                            System.out.println("::: Data update menu:::\n"
                                + "[1] First name\n"
                                + "[2] Last name\n"
                                + "[3] Email\n"
                                + "[4] Age\n"
                                + "[5] Identification\n"
                                + ":::Next, enter the option you want to update.:\n");
                            
                            opt = scanner.nextInt();
                            switch(opt){
                                case 1:
                                    System.out.println("enter the new name");
                                    first_name = scanner.nextLine();                               
                                    firstName.set(i, first_name = scanner.nextLine());
                                    System.out.println("successful data update!!!");
                                    break;
                                case 2:
                                    System.out.println("enter the new last name");
                                    last_name = scanner.nextLine();
                                    lastName.set(i, last_name = scanner.nextLine() );
                                    System.out.println("successful data update!!!");
                                    break;
                                case 3:
                                    System.out.println("enter the new emails");
                                    email = scanner.nextLine();
                                    emails.set(i, email = scanner.nextLine());
                                    scanner.close();
                                    System.out.println("successful data update!!!");
                                    break;
                                case 4:
                                    System.out.println("enter the new age");                                   
                                    ages.set(i, age = scanner.nextInt()); 
                                    scanner.nextLine();
                                    System.out.println("successful data update!!!");
                                    break;
                                case 5:
                                    System.out.println("enter the new identification");
                                    identifications.set(i, identification = scanner.nextInt());
                                    scanner.nextLine();
                                    System.out.println("successful data update!!!");
                                    break;
                                default :
                                    System.out.println("incorrect option!");

                            }
                       }else{
                            System.out.println("user does not exist");
                       }
                       
                    }
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                    break;
                case 5:
                    System.out.println("Enter your ID number to delete the user:");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    for(i = 0 ; i < firstName.size(); i +=1){
                        if(id == identifications.get(i)){
                            System.out.println("user N°:  " + (i+1) + " "
                                    + firstName.get(i) + " | "
                                    + lastName.get(i) + " | "
                                    + emails.get(i) + " | "
                                    + ages.get(i) + " | "
                                    + identifications.get(i) + "" );
                        
                            System.out.println("enter ( Y/y )" );
                         
                            res = scanner.nextLine(); 
                            
                            if(res.equals("y") || res.equals("Y")){
                                firstName.set(i, " ");
                                lastName.set(i, " ");
                                emails.set(i, " ");
                                ages.set(i, 0);
                                identifications.set(i, 0);
                            }
                            
                        }
                        
                         
                            
                    }
                    
                    
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                    break;
                case 6:
                    System.out.println("Bye bye");
                    menu_status = false;
                    break;
                default:
                    System.out.println("incorrect option!!!");
                    System.out.println("\n press any key to back to main menu");
                    key = scanner.nextLine();
                    break;
            }
        }
        
        
    } 
}
