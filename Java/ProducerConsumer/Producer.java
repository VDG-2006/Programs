package Java.ProducerConsumer;

public class Producer implements Runnable {
    private Buffer b;
    private String id;
    
    public Producer(Buffer b, String id){
        this.b=b;
        this.id=id;
    }

    @Override
    public void run(){
        try{
            for(int i=1;i<=5;i++){
                String val=id+(100+i);
                b.put(val);

                Thread.sleep((long)(Math.random()*1000));
            }
        } catch(InterruptedException ie){ ie.printStackTrace(); }
        System.out.println("Producer "+id+" finished!");
    }
}
