public class Counter{
 private int count;
 public Counter(){
    count=0;
 }   
 public void increment(){
    count=count+1;
 }
 public int getcount(){
    return count;
 }
 public void reset(){
    count=0;
 }
}
