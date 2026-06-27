class Discount{
       public static void main(String[] args){
               int t = 1400;
               int d = 30;
               discount(t,d);
}
       public static void discount(int t,int d){
                float DiscountPrice = t*(100-d)/100;
                      System.out.println("Discount price of T-shirt of "+t+" is : "+DiscountPrice);
}
}