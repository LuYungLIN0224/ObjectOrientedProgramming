
 /*   class One{
        public static void process(){
            System.out.print("Parent");
        }
    }
    class Two extends One{

        public static void process(){
            super.process();
            System.out.print("child");
        }
    }
    public class Main{
        public static void main(String args[]){
            One one= new Two();
            one.process();
        }
    }

*/

 import java.io.*;
 public class Main{
     public static void main(String args[]){
         CClass c=new CClass();
         c.print();
     }
 }

 class AClass{
     AClass(){
         System.out.print('A');
         public void print() {
                 System.out.print('1');
         }
     }
 }
 class BClass extends AClass{
     BClass(){
         System.out.print('B');
         public void print(){
            super.print();
             System.out.print('2');
         }
     }
     class CClass extends BClass{

           CClass(){};
             public void print(){

                 System.out.print('3');
             }
         }