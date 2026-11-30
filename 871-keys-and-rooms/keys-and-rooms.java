class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean vis[]=new boolean[n];
        Queue<Integer> q=new LinkedList<>();
        vis[0]=true;
        for(int r:rooms.get(0)){
            vis[r]=true;
        q.add(r);
        }

        while(!q.isEmpty()){
            int curr=q.poll();
            for(int key:rooms.get(curr)){
                if(!vis[key]){
                vis[key]=true;
                q.add(key);
                }
            }
        }
        for(int i=0;i<n;i++){
            if(!vis[i])return false;
        }
        return true;
        
    }
}