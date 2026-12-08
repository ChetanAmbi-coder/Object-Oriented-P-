interface notification{
    void send(String message);
    
}
class emailnotify implements notification{
    @Override
    public void send(String mesaage){
        System.out.println("sending message:"+message);

    }

}
class smsnotify implements notification{
    @Override
    public void send(String message){
        System.out.println("sending message:"+message);

    }
}
class phonenotify implements notifiaction{
    @Override
    public void send(String message){
        System.out.println("sending message:"+message);
    }
}
public class SEND{
    public static void main(String args[]){
        notification[] notify = new notification[3];
        notify[0] =  new  emailnotify();
        notify[1] = new  smsnotify();
        notify[2]  = new phonenotify();
        for(int i=0; i<=notify.length; i++){
            System.out.println("order shipped");
        }

    }
}