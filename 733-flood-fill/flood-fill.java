class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int initialColor=image[sr][sc];
        if(initialColor!=color){
            dfs(image,sr,sc,initialColor,color);
        }
        return image;        
    }
    private void dfs(int [][]image,int x,int y,int intColor,int col){
        if(x<0||x>=image.length||y<0||y>=image[0].length||image[x][y]!=intColor){
            return;
        }
        image[x][y]=col;
        dfs(image,x-1,y,intColor,col);
         dfs(image,x+1,y,intColor,col);
          dfs(image,x,y-1,intColor,col);
           dfs(image,x,y+1,intColor,col);
    }
}