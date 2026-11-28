class encaps{
     private int age;
     public int getage(){
        return age;
     }
     public void setage(int age){
        if(age>=18){
            this.age = age;
            System.out.println("you are eligible to vote");


        }else{
            System.out.println( "you'r not eligible  you are eligible for vote after  :");
            System.out.println(18-age + "years");
        }
     }
}
     public class Mad{
        public static void main(String[] args){
            encaps A = new encaps();
            A.setage(20);
            System.out.println("you are eligible and you'r age is:-" +A.getage());
             A.setage(2);
            System.out.println("you are  and you'r age is:-" +A.getage());

        
        }
     }
    

    
