import java.io.PrintWriter;   
import java.io.IOException;  
public class Test{
    public static void main(String[] args)
    {
        Counter cu=new Counter();
        Graph gthree=new Graph("g", 14);
        Node zero=new Node("zero");
        Node one=new Node("one",zero);
        Node two=new Node("two",zero);
        Node three=new Node("three",zero, one,two);
        Node four=new Node("four", one, two);
        Node fours=new Node("fours",four);
        Node foursa=new Node("foursa",fours);
        Node foursb=new Node("foursb", fours);
        Node foursaba=new Node("foursaba",foursa,foursb);
        Node foursabb=new Node("foursabb",foursa,foursb,foursaba);
        Node five=new Node("five");
        Node six=new Node("six", five);
        Node seven=new Node("seven",five, six);
        Node eight=new Node("eight", five, six, seven);
        gthree.addNode(eight);
        gthree.addNode(seven);
        gthree.addNode(six);
        gthree.addNode(five);
        gthree.addNode(fours);
        gthree.addNode(foursa);
        gthree.addNode(foursb);
        gthree.addNode(foursaba);
        gthree.addNode(foursabb);
        gthree.addNode(four);
        gthree.addNode(three);
        gthree.addNode(two);
        gthree.addNode(one);
        gthree.addNode(zero);
        array_Holder temp=new array_Holder(14);
        int t=mis2(gthree, cu, temp);
        System.out.println(t);
        cu.reset();
        t=mis3(gthree, cu, temp);
        System.out.println(t);
        cu.reset();
        present(60, 90, cu, "G");
        data(0,"A.txt");
        data(1,"B.txt");
        
    }
    //k=knuder e=kanter
    public static void present(int k, int e, Counter c, String name){
        Graph G=new Graph(name, k, e);
        Counter cu=c;
        array_Holder hold=new array_Holder(k+10);
        int s;
        System.out.println(" number of nodes "+k);
        s=mis3(G,c,hold);
        System.out.println("result mis3 "+name);
        System.out.println("size of set");
        System.out.println(s);
        System.out.println("number of braches");
        System.out.println(c.getcount());
        s=dummy_mis(G, hold);
        System.out.println("check result  "+name);
        System.out.println("size of set");
        System.out.println(s);
        c.reset();
        s=mis2(G, c, hold);
        System.out.println("result mis2 "+name);
        System.out.println("size of set");
        System.out.println(s);
        System.out.println("number of braches");
        System.out.println(c.getcount()); 
        c.reset();
    }
    //mode 0=full graf mode=1 halvfuld graf
    public static void data(int mode,String name){
        Counter c1=new Counter();
        Counter c2=new Counter();
        int calc;
        int i=10;
        try {
            PrintWriter myWriter = new PrintWriter(name);
          
        int[] store=new int[3];
        int[][] mis3=new int[10][10];
        int[][] mis2=new int[10][10];
        int[][] rmis3=new int[10][10];
        int[][] rmis2=new int[10][10];
        int[][] rdummis=new int[6][10];
        int[] genmis3=new int[10];
        int[] genmis2=new int[10];
        int t=0;
        while(i<101){
            if(mode==0){
                t=((i/2)+i);
            }
            if(mode==1){
                t=i;
            }
            for(int j=0;j<10;j++){
                instance(i, t, c1, c2,store);
                mis3[(i/10)-1][j]=c1.getcount();
                mis2[(i/10)-1][j]=c2.getcount();
                rmis3[(i/10)-1][j]=store[0];
                rmis2[(i/10)-1][j]=store[1];
                if(i<66){
                rdummis[(i/10)-1][j]=store[2];
                }
            }
            c1.reset();
            c2.reset();
            i=i+10;
        }

        for(int h=0;h<10;h++){
            int sum1=0;
            int sum2=0;
            for(int j=0;j<10;j++){
                sum1=mis3[h][j]+sum1;
                sum2=mis2[h][j]+sum2;
            }
            genmis3[h]=sum1/10;
            genmis2[h]=sum2/10;
        }   
            String b="b";
            for(int l=0;l<6;l++){
                for(int j=0;j<10;j++){
                    if(rmis2[l][j]==rmis2[l][j] && rdummis[l][j]==rmis2[l][j]){
                        b="true";
                    }else{
                        b="false";
                    }
                    myWriter.println(b);
                }
            }
        for(int j=0;j<10;j++){
        myWriter.println(" nodes "+(j+1)*10+" mis3 branch "+genmis3[j]+" mis2 branch "+genmis2[j]);
        }
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    //k=knuder e=kanter 
    public static void instance(int k, int e, Counter c1,Counter c2 ,int[] res){
        Graph G=new Graph("G", k, e);
        array_Holder hold=new array_Holder(k+10);
        int s;
        s=mis2(G,c2,hold);
        res[1]=s;
        s=mis3(G,c1,hold);
        res[0]=s;
        if(k<66){
        s=dummy_mis(G, hold);
        res[2]=s;
        }
    }
    public static int dummy_mis(Graph g,array_Holder h){
    if(g.Arraysize(0)+g.Arraysize(1)+g.Arraysize(2)+g.Arraysize(3)==0){
            return 0;
        }
        int count1=0;
        int count2=0;
        int j=0;
        int s=h.getSize();
        if(g.Arraysize(3)>0){
        j=g.Arraysize(3);
        Node copy=g.read(3);
        g.removeNode(copy);
        if(h.pushNode(copy)==0)
        {
            System.out.println("test");
        }
        count1=dummy_mis(g, h);
        for(int i=0;i<3;i++){
            g.removeNode(copy.getNeighbour(i));
            if(h.pushNode(copy.getNeighbour(i))==0)
            {
                System.out.println("test");
            }
        }
        count2=dummy_mis(g, h)+1;
        }else if(g.Arraysize(2)>0){
            j=g.Arraysize(2);
            Node copy=g.read(2);
            g.removeNode(copy); 
            if(h.pushNode(copy)==0)
            {
                System.out.println("test");
            }
            count1=dummy_mis(g, h);
            for(int i=0;i<2;i++){
                if(h.pushNode(copy.getNeighbour(i))==0)
                {
                    System.out.println("test");
                }
            }  
            for(int i=0;i<2;i++){
                g.removeNode(copy.getNeighbour(i));
            }
            count2=dummy_mis(g, h)+1;
        }else if(g.Arraysize(1)>0){
            j=g.Arraysize(1);
            Node copy=g.read(1);
            g.removeNode(copy); 
            if(h.pushNode(copy)==0)
            {
                System.out.println("test");
            }
            count1=dummy_mis(g, h); 
            g.removeNode(copy.getNeighbour(0));
            if(h.pushNode(copy.getNeighbour(0))==0)
            {
                System.out.println("test");
            }
            count2=dummy_mis(g, h)+1;
        }else if(g.Arraysize(0)>0){
            j=g.Arraysize(0);
            while(j>0){
            Node copy=g.read(0);
            g.removeNode(copy);
             if(h.pushNode(copy)==0)
            {
                System.out.println("test");
            }
            count1++;
            j=g.Arraysize(0);
            }
        }
        Node temp;
        for(int i=h.getSize();i>s;i--){
            temp=h.node_from_index(i-1);
            reattach(temp);
        }
        for(int i=h.getSize();i>s;i--){
            temp=h.popNode();
            g.addNode(temp);
        }
        if(count1>count2){
            return count1;
        }else{
            return count2;
        }

    }
    public static int mis2(Graph g,Counter c,array_Holder h){
    if(g.Arraysize(0)+g.Arraysize(1)+g.Arraysize(2)+g.Arraysize(3)==0){
            return 0;
    }
        int s=h.getSize();
        int count1=0;
        int count2=0;
        int count3=0;
        int count4=0;
        Node copy=null;
        int check=0;
        int j; 
        int t=reduce_1(g,h);
        count1=count1+t;
        count2=count2+t;
        t=reduce_0(g, h);
        count1=count1+t;
        count2=count2+t;
        count3=count1;
        count4=count1;
        if(g.Arraysize(2)>0){
            t=reduce_2_neighbor(g,h);
            count1=count1+t;
            count2=count2+t;
            t=reduce_1(g,h);
            count1=count1+t;
            count2=count2+t;
            t=reduce_0(g, h);
            count1=count1+t;
            count2=count2+t;
            j=g.Arraysize(2);
            while(j>0){
            if(g.read(2).getNeighbour(0).getdegree()==2
             && g.read(2).getNeighbour(1).getdegree()==2){
                    Node temp =g.read(2);
                    Node temp2=temp.getNeighbour(0);
                    Node temp3=temp.getNeighbour(1);
                    Boolean rombe=false;
                    Node copy2=null;
            for(int i=0;i<temp.getNeighbour(0).getdegree();i++){
            for(int k=0;k<temp.getNeighbour(1).getdegree();k++){
            if(temp2.getNeighbour(i)==temp3.getNeighbour(k) 
                            && temp2.getNeighbour(i)!=temp){
                                rombe=true;
                                copy2=temp.getNeighbour(0).getNeighbour(i);
                            }
                        }
                    }
                    if(rombe){
                        
                        g.removeNode(temp);
                        if(h.pushNode(temp)==0)
                            {
                                System.out.println("test");
                            }
                        
                        g.removeNode(copy2);  
                        if(h.pushNode(copy2)==0)
                        {
                            System.out.println("test");
                        }
                        count1=count1+2;
                        count2=count2+2;
                        g.removeNode(temp.getNeighbour(0));   
                        g.removeNode(temp.getNeighbour(1)); 
                        if(h.pushNode(temp.getNeighbour(0))==0)
                        {
                            System.out.println("test");
                        }
                        if(h.pushNode(temp.getNeighbour(1))==0)
                        {
                            System.out.println("test");
                        }
                        j=g.Arraysize(2); 
                    }
                    else{
                        j--;   
                    }
                }
                else{ 
                j--;
                }
            }
            if(g.Arraysize(2)>0){
                t=reduce_2_neighbor(g,h);
                count1=count1+t;
                count2=count2+t;
                t=reduce_1(g,h);
                count1=count1+t;
                count2=count2+t;
                t=reduce_0(g, h);
                count1=count1+t;
                count2=count2+t;
            }
            if(g.Arraysize(2)>0){
                check=1;
                copy=g.read(2);
                g.removeNode(copy);
                g.removeNode(copy.getNeighbour(0));   
                g.removeNode(copy.getNeighbour(1)); 
                c.increment();
                count1=mis2(g, c, h)+count1+1;

                reattach(copy.getNeighbour(0));
                reattach(copy.getNeighbour(1));
                g.addNode(copy.getNeighbour(0));
                g.addNode(copy.getNeighbour(1));
                for(int i=0;i<copy.getNeighbour(0).getdegree();i++){
                    Node tempo=copy.getNeighbour(0).getNeighbour(i);
                    if(tempo.get_next()!=tempo){
                    g.removeNode(tempo);
                    if(h.pushNode(tempo)<1)
                    {
                        System.out.println("test");
                    }
                    }
                }
                for(int i=0;i<copy.getNeighbour(1).getdegree();i++){
                   Node tempo=copy.getNeighbour(1).getNeighbour(i);
                    if(tempo.get_next()!=tempo){
                    g.removeNode(tempo);
                    if(h.pushNode(tempo)==0)
                    {
                        System.out.println("test");
                    }
                    }
                }
                c.increment();
                count2=mis2(g,c,h)+count2;
            }
        }
    if(g.Arraysize(3)>0 && check==0){
        int connect=0;
        j=g.Arraysize(3);
        copy=g.read(3);
        if(copy.getNeighbour(0).are_neighbours(copy.getNeighbour(1))){
            connect++;
        }
        if(copy.getNeighbour(0).are_neighbours(copy.getNeighbour(2))){
            connect++;
        }
        if(copy.getNeighbour(1).are_neighbours(copy.getNeighbour(2))){
            connect++;
        }
        array_Holder mirror= new array_Holder(10);
        Node neig;
        int l;
        switch(connect){
            case 0:
            if(has_mirrors(copy)){
                mirror=findmirrors(copy,mirror,0);
                g.removeNode(copy);
                for(int i=0; i<3;i++){
                g.removeNode(copy.getNeighbour(i)); 
                }
                c.increment();
                count1=mis2(g, c, h)+count1+1;
                for(int i=0; i<3;i++){
                    reattach(copy.getNeighbour(i)); 
                }
                for(int i=0; i<3;i++){
                    g.addNode(copy.getNeighbour(i)); 
                }
                l=mirror.getSize();
                for(int i=0; i<l;i++){
                    neig=mirror.popNode();
                    g.removeNode(neig);
                    if(h.pushNode(neig)==0)
            {
                System.out.println("test");
            }
                }
                c.increment();
                count2=mis2(g,c,h)+count2;
            }else{
                g.removeNode(copy);
                for(int i=0; i<3;i++){
                g.removeNode(copy.getNeighbour(i)); 
                }
                c.increment();
                count1=mis2(g, c, h)+count1+1;
                for(int i=0; i<3;i++){
                    reattach(copy.getNeighbour(i)); 
                }
                for(int i=0; i<3;i++){
                    g.addNode(copy.getNeighbour(i)); 
                }
                l=h.getSize();
                g.removeNode(copy.getNeighbour(0));
                h.pushNode(copy.getNeighbour(0));
                mirror=find_w(copy,copy.getNeighbour(0),mirror);
                for(int i=mirror.getSize();i>0;i--){
                neig=mirror.popNode();
                g.removeNode(neig);
                if(h.pushNode(neig)==0)
            {
                System.out.println("test");
            }
                }
                g.removeNode(copy.getNeighbour(1));
                h.pushNode(copy.getNeighbour(1));
                mirror=find_w(copy,copy.getNeighbour(1),mirror);
                for(int i=mirror.getSize();i>0;i--){
                neig=mirror.popNode();
                g.removeNode(neig);
                h.pushNode(neig);
                }
                c.increment();
                count2=mis2(g, c, h)+count2+2;
                for(int i=h.getSize();i>l;i--){
                    neig=h.node_from_index(i-1);
                    reattach(neig);
                    }
                for(int i=h.getSize();i>l;i--){
                        neig=h.popNode();
                        g.addNode(neig);
                    }
                g.removeNode(copy.getNeighbour(0));
                h.pushNode(copy.getNeighbour(0));
                mirror=find_w(copy,copy.getNeighbour(0),mirror);
                for(int i=mirror.getSize();i>0;i--){
                    neig=mirror.popNode();
                    g.removeNode(neig);
                    h.pushNode(neig);
                }
                g.removeNode(copy.getNeighbour(2));
                h.pushNode(copy.getNeighbour(2));
                mirror=find_w(copy,copy.getNeighbour(2),mirror);
                    for(int i=mirror.getSize();i>0;i--){
                    neig=mirror.popNode();
                    g.removeNode(neig);
                    h.pushNode(neig);
                    }
                    g.removeNode(copy.getNeighbour(1));
                    h.pushNode(copy.getNeighbour(1));
                    c.increment();
                    count3=mis2(g, c, h)+count3+2;
                    for(int i=h.getSize();i>l;i--){
                        neig=h.node_from_index(i-1);
                        reattach(neig);
                        }
                    for(int i=h.getSize();i>l;i--){
                            neig=h.popNode();
                            g.addNode(neig);
                        }
                        g.removeNode(copy.getNeighbour(1));
                        h.pushNode(copy.getNeighbour(1));
                        mirror=find_w(copy,copy.getNeighbour(1),mirror);
                        for(int i=mirror.getSize();i>0;i--){
                            neig=mirror.popNode();
                            g.removeNode(neig);
                            h.pushNode(neig);
                        }
                        g.removeNode(copy.getNeighbour(2));
                        h.pushNode(copy.getNeighbour(2));
                        mirror=find_w(copy,copy.getNeighbour(2),mirror);
                            for(int i=mirror.getSize();i>0;i--){
                            neig=mirror.popNode();
                            g.removeNode(neig);
                            h.pushNode(neig);
                            }
                            g.removeNode(copy.getNeighbour(0));
                            h.pushNode(copy.getNeighbour(0));
                            c.increment();
                            count4=mis2(g, c, h)+count4+2;
            }
            break;
            case 1:

            mirror=findmirrors(copy,mirror,1);
                g.removeNode(copy);
                for(int i=0; i<3;i++){
                g.removeNode(copy.getNeighbour(i)); 
                }
                c.increment();
                count1=mis2(g, c, h)+count1+1;
                for(int i=0; i<3;i++){
                    reattach(copy.getNeighbour(i)); 
                }
                for(int i=0; i<3;i++){
                    g.addNode(copy.getNeighbour(i)); 
                }
                l=mirror.getSize();
                for(int i=l; i>0;i--){
                    neig=mirror.popNode();
                    g.removeNode(neig);
                    h.pushNode(neig);
                }
                c.increment();
                count2=mis2(g,c,h)+count2;
            break;
            case 2:
            mirror=findmirrors(copy,mirror,2);
                g.removeNode(copy);
                for(int i=0; i<3;i++){
                g.removeNode(copy.getNeighbour(i)); 
                }
                c.increment();
                count1=mis2(g, c, h)+count1+1;
                for(int i=0; i<3;i++){
                    reattach(copy.getNeighbour(i)); 
                }
                for(int i=0; i<3;i++){
                    g.addNode(copy.getNeighbour(i)); 
                }
                l=mirror.getSize();
                for(int i=0; i<l;i++){
                    neig=mirror.popNode();
                    g.removeNode(neig);
                    h.pushNode(neig);
                }
                c.increment();
                count2=mis2(g,c,h)+count2;
            break;
            case 3:
            System.out.println("three");
            g.removeNode(copy);
                for(int i=0; i<3;i++){
                g.removeNode(copy.getNeighbour(i)); 
                }
                count1=mis2(g, c, h)+count1+1;
                for(int i=0; i<3;i++){
                    reattach(copy.getNeighbour(i)); 
                }
                for(int i=0; i<3;i++){
                    g.addNode(copy.getNeighbour(i)); 
                }
            break;
        }
    }
    if(copy!=null){
    reattach(copy);
    g.addNode(copy);
    }
    Node temp;
    for(int i=h.getSize();i>s;i--){
    temp=h.node_from_index(i-1);
    reattach(temp);
    }
    for(int i=h.getSize();i>s;i--){
        temp=h.popNode();
        g.addNode(temp);
    }
    int co=Math.max(Math.max(count1, count2),Math.max(count3, count4));
    return co;

}
    public static int mis3(Graph g, Counter c,array_Holder h){
    if(g.Arraysize(0)+g.Arraysize(1)+g.Arraysize(2)+g.Arraysize(3)==0){
        return 0;
    }
    int s=h.getSize();
    int count1=0;
    int count2=0;
    Node copy;
    int t=reduce_1(g,h);
    count1=count1+t;
    count2=count2+t;
    t=reduce_0(g,h);
    count1=count1+t;
    count2=count2+t;
    if(g.Arraysize(3)>0){
    copy=g.read(3);
    g.removeNode(copy);
    h.pushNode(copy);
    count1=count1+mis3(g,c,h);
    c.increment();
    g.removeNode(copy.getNeighbour(0));   
    h.pushNode(copy.getNeighbour(0));  
    g.removeNode(copy.getNeighbour(1));  
    h.pushNode(copy.getNeighbour(1));
    g.removeNode(copy.getNeighbour(2));
    h.pushNode(copy.getNeighbour(2));
    count2=count2+mis3(g,c,h)+1;
    c.increment();
    }
    else{if(g.Arraysize(2)>0){
    while(g.Arraysize(2)>0){
    copy=g.read(2);
    g.removeNode(copy);
    h.pushNode(copy);
    count1++;
    g.removeNode(copy.getNeighbour(0));    
    h.pushNode(copy.getNeighbour(0));
    g.removeNode(copy.getNeighbour(1)); 
    h.pushNode(copy.getNeighbour(1));
    }
    count1=count1+reduce_1(g, h);
    count1=count1+reduce_0(g, h);
    }
    }
    Node temp;
    for(int i=h.getSize();i>s;i--){
    temp=h.node_from_index(i-1);
    reattach(temp);
    }
    for(int i=h.getSize();i>s;i--){
        temp=h.popNode();
        g.addNode(temp);
    }
    if(count1>count2){
    return count1;
    }
    else return count2;
        }
    public static void reattach(Node ne){
        if( ne.getdegree()==1){
            ne.getNeighbour(0).addNode(ne);
        }
        if( ne.getdegree()==2){
            ne.getNeighbour(0).addNode(ne);
            ne.getNeighbour(1).addNode(ne);
        }
        if( ne.getdegree()==3){
            ne.getNeighbour(0).addNode(ne);
            ne.getNeighbour(1).addNode(ne);
            ne.getNeighbour(2).addNode(ne);
        }
    }
  
   //finder spejlinger af en knude
    public static array_Holder findmirrors(Node ne, array_Holder mirrors, int edges){
        Node firstmir=ne.getNeighbour(0);
        Node secondmir=ne.getNeighbour(1);
        Node thirdmir=ne.getNeighbour(2);
        if(edges==0){
        for(int i=0;i<firstmir.getdegree();i++){
            for(int j=0;j<secondmir.getdegree();j++){
                for(int l=0;l<thirdmir.getdegree();l++){
                    if(firstmir.getNeighbour(i)==secondmir.getNeighbour(j) 
                    && firstmir.getNeighbour(i)!=ne){
                        mirrors.pushNode(firstmir.getNeighbour(i));
                    }
                    if(firstmir.getNeighbour(i)==thirdmir.getNeighbour(l) 
                    && firstmir.getNeighbour(i)!=ne){
                        if(!dubmirror(mirrors, firstmir.getNeighbour(i), mirrors.getSize())){
                        mirrors.pushNode(firstmir.getNeighbour(i));
                        }
                    }
                    if(secondmir.getNeighbour(j)==thirdmir.getNeighbour(l) 
                    && secondmir.getNeighbour(j)!=ne){
                        if(!dubmirror(mirrors, secondmir.getNeighbour(j), mirrors.getSize())){
                        mirrors.pushNode(secondmir.getNeighbour(j));
                        }
                    }

                }
            }  
        }
    }else if(edges==1){
        if(firstmir.are_neighbours(secondmir)){
            for(int i=0;i<thirdmir.getdegree();i++){
                if(thirdmir.getNeighbour(i)!=ne){
                    mirrors.pushNode(thirdmir.getNeighbour(i));
                }
            }
            for(int i=0;i<firstmir.getdegree();i++){
                for(int j=0;j<secondmir.getdegree();j++){
                        if(firstmir.getNeighbour(i)==secondmir.getNeighbour(j) 
                        && firstmir.getNeighbour(i)!=ne){
                            if(!dubmirror(mirrors, firstmir.getNeighbour(i), mirrors.getSize())){
                            mirrors.pushNode(firstmir.getNeighbour(i));
                            } 
                        }
                    }
                }
        }else if(secondmir.are_neighbours(thirdmir)){
            for(int i=0;i<firstmir.getdegree();i++){
                if(firstmir.getNeighbour(i)!=ne){
                    mirrors.pushNode(firstmir.getNeighbour(i));
                }
            }
            for(int i=0;i<thirdmir.getdegree();i++){
                for(int j=0;j<secondmir.getdegree();j++){
                        if(thirdmir.getNeighbour(i)==secondmir.getNeighbour(j) 
                        && thirdmir.getNeighbour(i)!=ne){
                            if(!dubmirror(mirrors, thirdmir.getNeighbour(i), mirrors.getSize())){
                            mirrors.pushNode(thirdmir.getNeighbour(i));
                            } 
                        }
                    }
                }
        }else{
            for(int i=0;i<secondmir.getdegree();i++){
                if(secondmir.getNeighbour(i)!=ne){
                    mirrors.pushNode(secondmir.getNeighbour(i));
                }
            }
            for(int i=0;i<thirdmir.getdegree();i++){
                for(int j=0;j<firstmir.getdegree();j++){
                        if(thirdmir.getNeighbour(i)==firstmir.getNeighbour(j) 
                        && thirdmir.getNeighbour(i)!=ne){
                            if(!dubmirror(mirrors, thirdmir.getNeighbour(i), mirrors.getSize())){
                            mirrors.pushNode(thirdmir.getNeighbour(i));
                            } 
                        }
                    }
                }
        }
    }else{
        Node a=null;
        Node b=null;
        if(!firstmir.are_neighbours(secondmir)){
            a=firstmir;
            b=secondmir;
        }
        if(!firstmir.are_neighbours(thirdmir)){
            a=firstmir;
            b=thirdmir;
        }
        if(!secondmir.are_neighbours(thirdmir)){
            a=secondmir;
            b=thirdmir;
        }
        for(int i=0;i<a.getdegree();i++){
            if(a.getNeighbour(i)!=ne){
                mirrors.pushNode(a.getNeighbour(i));
            }
           
    } 
    for(int j=0;j<a.getdegree();j++){
                if(a.getNeighbour(j)!=ne){
                    if(!dubmirror(mirrors, b.getNeighbour(j), mirrors.getSize())){
                        mirrors.pushNode(b.getNeighbour(j));
                    }
                }
        }
    }
        return mirrors;
    }
    //cheker om en knude har spejlinger
    public static boolean has_mirrors(Node ne){
        Node firstmir=ne.getNeighbour(0);
        Node secondmir=ne.getNeighbour(1);
        Node thirdmir=ne.getNeighbour(2);
        for(int i=0;i<firstmir.getdegree();i++){
            for(int j=0;j<secondmir.getdegree();j++){
                for(int l=0;l<thirdmir.getdegree();l++){
                    if(firstmir.getNeighbour(i)==secondmir.getNeighbour(j) 
                    && firstmir.getNeighbour(i)!=ne){
                        return true;
                    }
                    if(firstmir.getNeighbour(i)==thirdmir.getNeighbour(l) 
                    && firstmir.getNeighbour(i)!=ne){
                       return true;
                        
                    }
                    if(secondmir.getNeighbour(j)==thirdmir.getNeighbour(l) 
                    && secondmir.getNeighbour(j)!=ne){
                        return true;
                    }

                }
            }  
        }
        return false;
    }
    public static boolean dubmirror(array_Holder fmirrors, Node pmirror, int nmirror){
        for(int i=0;i<nmirror;i++){
            if(fmirrors.node_from_index(i)==pmirror){
                return true;
            }
        }
        return false;
    }
    public static array_Holder find_w(Node or, Node ne,array_Holder w){
        for(int i=0;i<ne.getdegree();i++){
            if(ne.getNeighbour(i)!=or){
                w.pushNode(ne.getNeighbour(i));
            }
        }
        return w;
    }
    public static int reduce_0(Graph g, array_Holder h){
        int count=0;
        Node copy;
        int i=g.Arraysize(0);
        while(i>0){
        copy=g.read(0);    
        g.removeNode(copy);
        h.pushNode(copy);
        count++;
        i=g.Arraysize(0);
        }
        return count;
    }
        public static int reduce_1(Graph g, array_Holder h){
        int count=0;
        int j=g.Arraysize(1);
        if(j>0){
        while(j>0){
        Node copy=g.read(1);
        Node n2=copy.getNeighbour(0);
        g.removeNode(copy);
        h.pushNode(copy);
        g.removeNode(copy.getNeighbour(0));
        h.pushNode(copy.getNeighbour(0));  
        count++;
        j=g.Arraysize(1);
            }
        }
        return count;
    }
        public static int reduce_2_neighbor(Graph g, array_Holder h){
            int j=g.Arraysize(2);
            int count=0;
            Node copy;
            while(j>0){
            copy=g.read(2);
            if(copy.getNeighbour(0).are_neighbours(copy.getNeighbour(1))){
            g.removeNode(copy);  
            h.pushNode(copy);
            g.removeNode(copy.getNeighbour(0));
            h.pushNode(copy.getNeighbour(0));
            g.removeNode(copy.getNeighbour(1)); 
            h.pushNode(copy.getNeighbour(1)); 
            count++;
            j=g.Arraysize(2);
            }
            else{ 
                j--;
            }
                }
            return count;
    }
}
