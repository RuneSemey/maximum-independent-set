import java.lang.Math;
import java.util.Random;
public class Graph{
    String name;
    Node zero;
    Node one;
    Node two;
    Node three;
    Node begin;
    Node end;
    Node begin1;
    Node end1;
    Node begin2;
    Node end2;
    Node begin3;
    Node end3;
    int izero;
    int ione;
    int itwo;
    int ithree;
    int gsize;
    public Graph(String nam,int n)
    {
        name=nam;
        izero=0;
        ione=0;
        itwo=0;
        ithree=0;
        gsize=n;
        begin=new Node("begin");
        end=new Node("end");
        begin1=new Node("begin1");
        end1=new Node("end1");
        begin2=new Node("begin2");
        end2=new Node("end2");
        begin3=new Node("begin3");
        end3=new Node("end3");
        begin.set_next(end);
        end.set_prev(begin);
        begin1.set_next(end1);
        end1.set_prev(begin1);
        begin2.set_next(end2);
        end2.set_prev(begin2);
        begin3.set_next(end3);
        end3.set_prev(begin3);
        zero=end;
        one=end1;
        two=end2;
        three=end3;
    }
    public Graph(String nam,int n,int p){
        Node[] temp=new Node[n];
        Random rand = new Random();
        int f=n;
        int j=-1;
        int k=-1;
        name=nam;
        izero=0;
        ione=0;
        itwo=0;
        ithree=0;
        gsize=n;
        begin=new Node("begin");
        end=new Node("end");
        begin1=new Node("begin1");
        end1=new Node("end1");
        begin2=new Node("begin2");
        end2=new Node("end2");
        begin3=new Node("begin3");
        end3=new Node("end3");
        begin.set_next(end);
        end.set_prev(begin);
        begin1.set_next(end1);
        end1.set_prev(begin1);
        begin2.set_next(end2);
        end2.set_prev(begin2);
        begin3.set_next(end3);
        end3.set_prev(begin3);
        zero=end;
        one=end1;
        two=end2;
        three=end3;
          for(int i=0;i<n;i++){
                temp[i]=new Node((""+i));
        }   
        if(p<((int)(Math.floor(n/2)+n)+1)){
        for(int i=0;i<p;i++){
            if(f>1){
                Boolean legal=false;
                int fin=0;
                while(!legal && f>fin ){
                j=rand.nextInt(f);
                k=j;
                int check=0;
                while(j==k && f>fin){
                if(check==0){
                k=rand.nextInt(f);
                check=1;    
                }
                else{
                    k=(f-1)-j;
                    fin++;
                }
                }
                //checker at de to knuder ikke er ens, har plads til en nabo og ikke allerede har været et par
                if(j!=k && temp[j].getdegree()!=3 && temp[k].getdegree()!=3 && !(temp[j].are_neighbours(temp[k]))){
                legal=true;
                }
                if(!legal && temp[j].getdegree()==3){
                    f--;
                    finishnode(temp, j,f);
                }
                if(!legal && temp[k].getdegree()==3){
                    f--;
                    finishnode(temp, k,f);
                }
                }
                if(legal){
                  temp[j].addNode(temp[k]); 
                }
            
            }
        }
        
        for(int i=0;i<f;i++){
            readdNode(temp[i]);
        }
    
        }else{
            System.out.println("too many paths get an empty graph instead");
        }
    }
    private void finishnode(Node[] temp, int in,int limit){
        Node n=temp[in];
        readdNode(n);
        for(int i=in;i<limit;i++){
            temp[i]=temp[i+1];
        }
        
    }
    public Node end(int i){
        switch (i) {
            case 0:
                return end;
            case 1:
                return end1;
            case 2:
                return end2;
            case 3:
                return end3;
            default:
            return null;
        }
    }
    public int size(){
        return gsize;
    }
    public int Arraysize(int array){
        switch (array) {
            case 0:
                return izero;
            case 1:
                return ione;
            case 2:
                return itwo;
            case 3:
                return ithree;
            default:
                return 0;
        }
    }
    public void addNodes(Node[] ane){
        for(int i=0;i<ane.length;i++){
            addNode(ane[i]);
        }
    }
    //for en node det er sikkert at alle dens naboer er i de rette pladser i grafen
    public void readdNode(Node ne){
        if(ne.get_next()==ne){
            if( ne.getdegree()==0){
                ne.set_prev(zero.get_prev());
                zero.set_prev(ne);
                ne.set_next(zero);
                zero=ne;
                izero++;
            }
    
            if( ne.getdegree()==1){
                ne.set_prev(one.get_prev());
                one.set_prev(ne);
                ne.set_next(one);
                one=ne;
                ione++;
            }
            if( ne.getdegree()==2){
                ne.set_prev(two.get_prev());
                two.set_prev(ne);
                ne.set_next(two);
                two=ne;
                itwo++; 
            }
            if( ne.getdegree()==3){
                ne.set_prev(three.get_prev());
                three.set_prev(ne);
                ne.set_next(three);
                three=ne;
                ithree++;
            }
        }
    }
    public void addNode(Node ne){
        Node neig;
        if(ne.get_next()==ne){
        if( ne.getdegree()==0){
            ne.set_prev(zero.get_prev());
            zero.set_prev(ne);
            ne.set_next(zero);
            zero=ne;
            izero++;
        }

        if( ne.getdegree()==1){
            for(int i=0;i<ne.getdegree();i++){
                correctneighbor(ne.getNeighbour(i));
                neig=ne.getNeighbour(i);
                if(neig.get_next()!=neig){
                neig.set_prev(neig);
                neig.set_next(neig);
                readdNode(neig);
            }
            }
            ne.set_prev(one.get_prev());
            one.set_prev(ne);
            ne.set_next(one);
            one=ne;
            ione++;
        }
        if( ne.getdegree()==2){
            for(int i=0;i<ne.getdegree();i++){
                correctneighbor(ne.getNeighbour(i));
                neig=ne.getNeighbour(i);
                if(neig.get_next()!=neig){
                neig.set_prev(neig);
                neig.set_next(neig);
                readdNode(neig);
            }
               
            }
            ne.set_prev(two.get_prev());
            two.set_prev(ne);
            ne.set_next(two);
            two=ne;
            itwo++; 
        }
        if( ne.getdegree()==3){
            for(int i=0;i<ne.getdegree();i++){
                correctneighbor(ne.getNeighbour(i));
                neig=ne.getNeighbour(i);
                if(neig.get_next()!=neig){
                neig.set_prev(neig);
                neig.set_next(neig);
                readdNode(neig);
            }  
            }
            ne.set_prev(three.get_prev());
            three.set_prev(ne);
            ne.set_next(three);
            three=ne;
            ithree++;
        }
        }
        
    }
   public Node read(int array){
    switch (array) {
             case 0:
                if(izero>0){
                 return zero;
                }
                else{return null;}
              case 1:
                if(ione>0){
                 return one;
                }
                else{return null;}
                case 2:
                if(itwo>0){
                 return two;
                }
                else{return null;}
             case 3:
             if(ithree>0){
                 return three;
                }else{return null;}
             default:
                 return null;
         }
   } 
   public void removeNode(Node ne){
        if(ne!=null){
            if(ne.get_next()!=ne){
        
        Node a=ne.get_prev();
        Node b=ne.get_next();
        b.set_prev(a);
        a.set_next(b);
        switch(ne.getdegree()){
            case 0:
            if(zero.name==ne.name){
            zero=b;
            zero.set_prev(begin);
            begin.set_next(zero);
            }
            izero--;
            break;
        case 1:
        if(one.name==ne.name){
        one=b;
        one.set_prev(begin1);
        begin1.set_next(one);
        }
        ione--;
        break;
        case 2:
        if(two.name==ne.name){
        two=b;
        two.set_prev(begin2);
        begin2.set_next(two);
        }
            itwo--;
            break;
        
        case 3:
        if(three.name==ne.name){
        three=b;
        three.set_prev(begin3);
        begin2.set_next(three);
            }
        ithree--;
        break;
        
        }
        ne.set_next(ne);
        ne.set_prev(ne);
        if(ne.getdegree()>0){
            
            for(int i=0;i<ne.getdegree();i++){
                correctneighbor(ne.getNeighbour(i));
                
            }
            ne.removeNode();
            Node neig;
            for(int i=0;i<ne.getdegree();i++){
                neig=ne.getNeighbour(i);
                neig.set_prev(neig);
                neig.set_next(neig);
                readdNode(neig);
            }
        }
        }
        else{System.out.println("node is not part of the graph");}
    }else{System.out.println("not a node");}
        
}
    public int nodeIndex( int num){
        switch (num) {
            case 0:
                return izero;
            case 1:
                return ione;
            case 2:
                return itwo;
            case 3:
                return ithree;
           
            default:
                return -1;
           }
    }
    public int nodeIndexnum(Node ne){
        if( ne.getdegree()==0){
            return 0;
        }
        if( ne.getdegree()==1){
            return 1;
        }
        if( ne.getdegree()==2){
            return 2;
        }
        else{
        return 3;
        }
    }    
    public void correctneighbor(Node ne){
        if(ne.get_next()!=ne){
            Node a=ne.get_prev();
            Node b=ne.get_next();
            a.set_next(b);
            b.set_prev(a);
            Node temp;
            int degree=-1;
            temp=ne;
            while(temp.get_next()!=temp){
                temp=temp.get_next();
            }
            if(temp==end){
                degree=0;
            }
            if(temp==end1){
                degree=1;
            }
            if(temp==end2){
                degree=2;
            }   
            if(temp==end3){
                degree=3;       
            }
            switch(degree){
                case 0:
                izero--;
                if(zero.name==ne.name){
                    zero=b;
                    zero.set_prev(begin);
                    begin.set_next(zero);
                }
                break;
                case 1:
                ione--;
                if(one.name==ne.name){
                    one=b;
                    one.set_prev(begin1);
                    begin1.set_next(one);
                }
                break;
            case 2:
                itwo--;
                if(two.name==ne.name){
                    two=b;
                    two.set_prev(begin2);
                    begin2.set_next(two);
                }
                break;
            case 3:
                ithree--;
                if(three.name==ne.name){
                    three=b;
                    three.set_prev(begin3);
                    begin3.set_next(three);
                }
                break;
            }
    }
    }    
                
}