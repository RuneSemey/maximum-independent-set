public class array_Holder{
    private int size;
    private Node[] array;
    public array_Holder(int num){
       array=new Node[num];
       size=0;
    }   
    public int pushNode(Node ne){
      boolean found=false;
      if(ne!=null){
      for(int i=0; i<size;i++){
         if(array[i]==ne){
            found=true;
         }
      }
      if(!found){
      array[size]=ne;
       size++;
       return 1;
      }else{
         return 0;
      }
   }else{
      return -1;
   }
    }
    public Node popNode(){
       if(size>0){
       size--;  
       return array[size];
       }
       return null;
    }
    public Node node_from_index(int i){
      return array[i];
    }
    public int getSize(){
      return size;
    }
    
   }