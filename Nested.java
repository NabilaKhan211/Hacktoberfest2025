public class Nested{
   public static void main (String[] args){

int number = 2;

if (number % 2 == 0){
  
  if (number % 4 == 0 ){
    System.out.println( number +" : Number is divisible by 4 ");
   }
  else{
     System.out.println("Not divisible by 4");    
   }

}
else{
   System.out.println("Number is odd");
}

}
}
