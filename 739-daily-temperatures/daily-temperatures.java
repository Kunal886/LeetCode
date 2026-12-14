class Solution {
    public int[] dailyTemperatures(int[] arr) {
        Stack<Integer> st=new Stack<>();


        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]>arr[st.peek()]){
                int t=st.peek();
                arr[st.pop()]=i-t;
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            arr[st.pop()]=0;
        }
        return arr;
    }
}