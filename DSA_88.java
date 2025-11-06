import java.util.*;
public class DSA_88 {
    public static void insert(PriorityQueue<Integer> q, int k){
        q.add(k);
    }
    public static boolean find(PriorityQueue<Integer> q, int k){
        return q.contains(k);
    }
    public static int delete(PriorityQueue<Integer> q){
        return q.poll();
    }

    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int[] a = {10, 5, 8, 12, 18, 19};
        int[] b = {5, 12, 6, 8};
        for(int ans : a){
            insert(pq, ans);

            
        }
        for(int query : b){
            if(find(pq, query)){
                System.out.print(1 + " ");
                System.out.print(pq.peek() + " ");
                delete(pq);
                
                
               

            }
            System.out.print(-1);
        }
    }

}

