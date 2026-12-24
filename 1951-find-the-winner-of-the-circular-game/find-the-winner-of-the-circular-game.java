class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q=new LinkedList<>();
        int a=1;
        while(q.size()<n){
            q.add(a++);
        }

        while(q.size()>1){
          for(int i=1;i<k;i++){
            q.add(q.poll());
          }
          q.remove();
            
        }
        return q.poll();
    }
}