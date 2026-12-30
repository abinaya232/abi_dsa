class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n=deck.length;
        int res[]=new int[n];
        Arrays.sort(deck);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++){
            q.offer(i);
        }
        for(int card:deck){
            int index=q.poll();
            res[index]=card;

            if(!q.isEmpty()){
                q.offer(q.poll());
            }
        }
return res;

    }
}