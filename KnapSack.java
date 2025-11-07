class Item{
    int weight,value;
    double profit;
    Item(int weight, int value){
        this.weight=weight;
        this.value=value;
        profit=(double)value/weight;
    }
}
public class KnapSack {
    static void sort(Item[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i].profit<arr[j].profit){
                    Item temp =arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
    static double solve(Item[] arr, int cap){
        sort(arr);
        int totalW=0;
        double totalV=0;
        for(int i=0;i<arr.length;i++){
            if(totalW+arr[i].weight <= cap){
                totalW += arr[i].weight;
                totalV += arr[i].value;
            }
            else{
                int remaining = cap - totalW;
                totalV += arr[i].profit * (double)remaining;
                break;
            }
        }
        return totalV;
    }
    
    
    
    
    public static void main(String[] args){
        Item[] arr = new Item[3];
        arr[0]=new Item(30,120);
        arr[1]=new Item(10,60);
        
        arr[2]=new Item(20,100);
        
        
        System.out.println(solve(arr,50));
    }
}
