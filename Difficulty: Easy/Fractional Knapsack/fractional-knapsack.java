// /*class Solution {
//     static class Item {
//         int value, weight;

//         Item(int value, int weight) {
//             this.value = value;
//             this.weight = weight;
//         }
//     }

//     double fractionalKnapsack(int[] values, int[] weights, int W) {
//         int n = values.length;
//         Item[] items = new Item[n];

//         for (int i = 0; i < n; i++) {
//             items[i] = new Item(values[i], weights[i]);
//         }

//         // Sort by value/weight ratio (highest first)
//         Arrays.sort(items, (a, b) ->
//             Double.compare(
//                 (double)b.value / b.weight,
//                 (double)a.value / a.weight
//             )
//         );

//         double ans = 0;

//         for (Item item : items) {
//             if (W >= item.weight) {
//                 // Take complete item
//                 ans += item.value;
//                 W -= item.weight;
//             } else {
//                 // Take fraction of item
//                 ans += (double)item.value * W / item.weight;
//                 break;
//             }
//         }

//         return ans;
//     }
// }*/

class Solution{
     double fractionalKnapsack(int[] val, int[] wt, int W) {
         double ratio[][] = new double[val.length][2];
         //0th col- idx,1st row-ratio
         
         for(int i=0;i<val.length;i++){
             ratio[i][0]=i;
             ratio[i][1]=val[i]/(double)wt[i];
         }
         
         //sort in ascending order
         Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
         double finalVal=0;
         int cap=W;
    
         
         for(int i=ratio.length-1;i>=0;i--){
             int idx=(int)ratio[i][0];
             if(cap>=wt[idx]){
                 finalVal+=val[idx];
                 cap-=wt[idx];
             }else{
                 //fractional part include
                 finalVal+=(ratio[i][1]*cap);
                 //finalVal+=(W*val[idx])/wt[idx];
                 cap=0;
                 break;
             }
         }
         return finalVal;
     }
}