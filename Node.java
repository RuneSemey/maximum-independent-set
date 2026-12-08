class Node{
    String name;
    private Node[] neighbour;
    private Node prev;
    private Node next;
    private int degree=0;
    Node(String nam){
        this.name=nam;
        this.next=this;
        this.prev=this;
        neighbour=new Node[3];
    }
 Node(String nam,Node a){
    name=nam;
    this.next=this;
    this.prev=this;
    neighbour=new Node[3];
    this.addNode(a);
}
 Node(String nam,Node a, Node b){
    name=nam;
    this.next=this;
    this.prev=this;
    neighbour=new Node[3];
    this.addNode(a);
    this.addNode(b);
}
 Node(String nam,Node a, Node b, Node c){
    name=nam;
    this.next=this;
    this.prev=this;
    neighbour=new Node[3];
    this.addNode(a);
    this.addNode(b);
    this.addNode(c);
}
public void addNode(Node a){
    boolean dub=false;
    if(this==a){
        System.out.println(" something is wrong");
    }
    if(degree<3){
    for(int i=0; i<degree;i++){
        if(neighbour[i]==a){
            dub=true;
        }
    }
    if(!dub){
    neighbour[degree]=a;
    degree++;
    }
    boolean found=false;
    for(int i=0;i<a.degree;i++){
        if(a.neighbour[i]==this){
            found=true;
        }
    }
    if(!found){
        a.addNode(this);
    }}else{
    }
} 
public void set_next(Node ne){
    this.next=ne;
}
public void set_prev(Node ne){
    this.prev=ne;
}
public Node get_prev(){
    return prev;
}
public Node get_next(){
    return next;
}
public void removeNode(){
    for( int i=0;i<this.degree;i++){
    this.removeNeighbour(this.neighbour[i]);
   }

}
//fjener refencer til en der blevet fjeneret i grafen fra dens naboer
public void removeNeighbour(Node a){
    boolean found=false;
    for(int i=0;i<a.degree-1;i++){
        if(this==a.neighbour[i]){
            found=true;
        }
        if(found){
            a.neighbour[i]=a.neighbour[i+1];
        }
    }
    if(found || this==a.neighbour[a.degree-1]){
        a.degree--;
    }
} 
public  int getdegree(){
        return degree;
    }
public Node[] getNeighbourhood() {
    return neighbour;
}
public Node getNeighbour(int num) {
    if(num<degree){
    return neighbour[num];
    }
    return null;
}
    public boolean are_neighbours(Node ne){
        boolean found=false;
        for(int i=0;i<degree;i++){
            if(this.neighbour[i]==ne){
                found=true;
            }
        }
        return found;
    }
}