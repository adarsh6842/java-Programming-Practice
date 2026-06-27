class SubjectsPercentage{
       public static void main(String[] args){
               int a=49;
               int b=54;
               int c=29;
               int d=43;
               int e=42;
                     Percentage(a, b, c, d, e);
}
       public static void Percentage(int a, int b, int c, int d, int e){
               float p = (a+b+c+d+e)/500*100;
                      System.out.println("Percentage of 5 subjects is: "+p);
}
}