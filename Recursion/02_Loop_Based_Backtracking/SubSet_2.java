public class SubSet_2 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();
       
       solve(nums,0,new ArrayList<>(),ans);

       return ans;
    }


  private void solve(int []arr , int idx , List<Integer> temp , List<List<Integer>> ans ){
  
        ans.add(new ArrayList<>(temp));

   for( int i = idx ; i< arr.length ; i++){
    if(i > idx && arr[i] == arr[i-1]){
        continue;
    }
    //chhose
    temp.add(arr[i]);

    //Explore
    solve(arr, i+1 , temp, ans);

    //backtrack
    temp.remove(temp.size()-1);
   }
  }
}
