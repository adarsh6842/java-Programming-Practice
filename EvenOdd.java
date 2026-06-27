class EvenOdd{
       public static void main(String[] args){
               int a=10;
         
                    Check(a);
}    
       public static void Check(int a){
                int b=a%2;
                     if(b==0){
                         System.out.println("Given number "+a+" is even number");
}
                       else if(b!=0){
                         System.out.println("Given number "+a+" is odd number");
}
                         
}
}