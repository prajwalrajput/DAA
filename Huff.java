class Node{
    char ch;
    int freq;
    Node L, R;
    Node(char ch, int freq){
        this.ch=ch;
        this.freq=freq;
        L=R=null;
    }
}
public class Huff {
    static Node build(char[] chars, int[] freq){
        int n=chars.length;
        Node[] nodes=new Node[n*2];
        boolean[] used=new boolean[n*2];
        for(int i=0;i<n;i++){
            nodes[i]= new Node(chars[i],freq[i]);
        }
        int totalnodes=n;
        for(int i=1;i<n;i++){
            int x = findmin(nodes, used, totalnodes );
            used[x]=true;
            int y = findmin(nodes, used, totalnodes );
            used[y]=true;

            Node newnode = new Node('-',nodes[x].freq+nodes[y].freq);
            newnode.L=nodes[x];
            newnode.R=nodes[y];

            nodes[totalnodes++]=newnode;
        }
        return nodes[totalnodes-1];
    }
    static int findmin(Node[] nodes, boolean[] used, int n){
        int min= Integer.MAX_VALUE;
        int mini=-1;
        for(int i=0;i<n;i++){
            if(nodes[i].freq<min && used[i]==false){
                min=nodes[i].freq;
                mini=i;
            }
        }
        return mini;
    }
    static void print(Node root,String code){
        if(root==null){
            return;
        }
        if(root.L==null && root.R==null){
            System.out.println(root.ch+":"+code);
        }
        print(root.L,code+"0");
        print(root.R,code+"1");
    }
    public static void main(String[] arg){
        char[] chars = {'a','b','c','d'};
        int[] freq = {20,5,4,1};
        Node root = build(chars,freq);
        print(root,"");
    }
}
