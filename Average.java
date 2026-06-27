class Average{
       public static void main(String[] args){
                int a=23;
                int b=13;
                int c=9;
                avg(a, b, c);
}
       public static void avg(int a, int b, int c){
                float avg= (a+b+c)/3;
                System.out.println("Average of "+a+", "+b+" & "+c+" is : " +avg);
}
}