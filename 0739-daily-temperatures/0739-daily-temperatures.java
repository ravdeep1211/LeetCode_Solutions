class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n= temperatures.length;
        Stack<Integer> st = new Stack<>();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()]){
                int a=st.pop();
                arr[a]=i-a;
            }
            st.push(i);
        }
        return arr;
    }
}
