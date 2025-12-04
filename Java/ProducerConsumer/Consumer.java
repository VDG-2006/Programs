package Java.ProducerConsumer;

public class Consumer implements Runnable {
    private Buffer b;
    private String id;

    public Consumer(Buffer b, String id){
        this.b=b;
        this.id=id;
    }

    @Override
    public void run(){
        try{
            for(int i=1;i<=5;i++){
                String val=b.get();
                System.out.println("Consumer "+id+" consumed "+val);

                Thread.sleep((long)(Math.random()*1000));
            }
        } catch(InterruptedException ie){
            ie.printStackTrace();
        }
    }
}
