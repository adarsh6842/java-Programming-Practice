class Fahrenheit{
       public static void main(String[] args){
               int c=39;
                  Convert(c);
}
       public static void Convert(int c){
                float f= (float)(c*1.8)+32;
                        System.out.println("Temperature in Fahrenheit of celcious "+c+" is :"+f+" Degree Fahrenheit");
}
}