abstract class  Dummy{
    abstract void display();
    abstract void show();

}
abstract class  AB extends Dummy{
    void show(){
        System.out.println("dummy dummy dummmmy dummy dummy dumy");
    }
    
}
class Abstract extends AB{
   void display(){
     System.out.println("dummy constructor");
   }
  
    
   
    public static void main(String[] args){
        Abstract  d = new Abstract ();
        d.display();
        d.show();
       
       
        
       
        
    }
}