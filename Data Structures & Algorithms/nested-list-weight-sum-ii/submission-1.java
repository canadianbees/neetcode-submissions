/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */


/*
v * weight
v * (maxDepth - d + 1)
E(v) * (maxDepth - d + 1)
E(v)*maxDepth - E(v)d + E(v)
E(v)*maxDepth + E(v) - E(v)d
E(v)*(maxDepth + 1) - E(v)d
simpleSum*(MaxDepth+1)- weightedSum



*/
class Solution {

    private int simpleSum = 0;
    private int weightedSum = 0;
    private int maxDepth = 0;

    public int depthSumInverse(List<NestedInteger> nestedList) {

        for(NestedInteger nestedInt: nestedList){

            dfs(nestedInt,1);
        }



        return simpleSum * (maxDepth+1) - weightedSum;
    }


    public void dfs(NestedInteger nestedInteger, int depth){

            if(nestedInteger.isInteger()){
                int val = nestedInteger.getInteger();
                simpleSum += val;
                weightedSum += val*depth;
                maxDepth = depth;
            }

            else{

                for(NestedInteger nestedInt: nestedInteger.getList()){
                    dfs(nestedInt, depth +1);
                }


            }




    }
}
