import java.util.Stack;

class Solution {
    public int largestRectangleArea(int[] heights) {

        int n = heights.length;
        int best = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {

            int currentHeight;
            if(i==n){
                currentHeight=0;
            }else{
                currentHeight=heights[i];
            }
            while (!stack.isEmpty() && heights[stack.peek()]>=currentHeight) {

                int topIndex=stack.pop();
                int height=heights[topIndex];

                int leftWall;
                if(stack.isEmpty()){
                    leftWall=-1;
                }else{
                    leftWall=stack.peek();
                }
                

                int rightWall =i ;
                int w=rightWall-leftWall-1;
                int area=w*height;
                best=Math.max(best,area);    
            }

            stack.push(i);         
        }

        return best;
    }
}