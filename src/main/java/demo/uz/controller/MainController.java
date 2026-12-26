package demo.uz.controller;

import org.springframework.stereotype.Controller;

import java.util.Scanner;
@Controller
public class MainController {

    public void start(){
        boolean loop = true;
        while (loop){
            showMenu();
            int action  = enterAction();
            switch (action){
                case 1:
                    //
                    break;
                case 2:
                    //
                    break;
                case 3:
                    //
                    break;
                case 0:
                    loop = false;
                    break;
                default:
                    System.out.println(" Sal etibor bilan qarang actionda qanday malumot tanlash kerakligini ! ");
                    break;

            }
        }
    }

    public void showMenu(){
        System.out.println("---- Menu ----");
        System.out.println("1. Login ");
        System.out.println("2. Registration ");
        System.out.println("3. Make Pat ");
        System.out.println("0. Exit ");
    }

    public int enterAction(){
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Enter Number: ");
        return scanner.nextInt();
    }
}
