class BillGst{
       public static void main(String[] agrs){
               int p=350;
               int q=2;
               int g=18;
                    Count(p, q, g);
}
       public static void Count(int p, int q, int g){
                float b= (p*q)+(p*q*g/100.0f);
                       System.out.println("Pizza Price :"+p+" per piece");
                       System.out.println("Quantity of Pizza :"+q);
                       System.out.println("Gst include  in total bill "+g+"  %");
                       System.out.println("Total bill "+b);



} 
}