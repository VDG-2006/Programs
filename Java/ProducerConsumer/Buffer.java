package Java.ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class Buffer {
    private Queue<String> b;
    private int c;

    public Buffer(int c){
        this.b=new LinkedList<>();
        this.c=c;
    }

    public synchronized void put(String val) throws InterruptedException{
        while(b.size()==c){
            System.out.println("Buffer full Waiting");
            wait();
        }
        b.add(val);
        notifyAll();
    }

    public synchronized String get() throws InterruptedException{
        while(b.isEmpty()){
            System.out.println("Buffer empty Waiting");
            wait();
        }
        String val=b.poll();
        notifyAll();
        return val;
    }

    public int getSize(){ return b.size();}
}
