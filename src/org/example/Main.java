package org.example;


import java.util.Scanner;

class MyThread implements Runnable{
    public void run(){
    }

}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        int sec=0;
        int min=0;
        int hour=0;
        boolean on;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for turn on watch and 2 for not turning on");
        int a = sc.nextInt();
        if (a==1)on=true;
        else on=false;
     MyThread th = new MyThread();
     Thread clock= new Thread(th);
     clock.start();
     try {
         while (on){
             clock.sleep(1000);
             sec+=1;
             if (sec==60){
                 min+=1;
                 sec=0;

             }
             if (min==60){
                 hour+=1;
                 min=0;
             }
             if (hour==24){
                 hour=0;
                 min=0;
                 sec=0;
             }
             System.out.println(hour+" : "+min+" : "+sec);
         }
     }catch (Exception e){

     }
    }
    }
