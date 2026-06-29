import java.util.*;
class queueop1{
public static void main(String[] args){
Queue<String> queue = new LinkedList<>();
queue.offer("madhi");
queue.offer("janani");
queue.offer("gayu");
System.out.println(queue);
while(!queue.isEmpty()){
System.out.println(""+queue.poll());
}
}}

