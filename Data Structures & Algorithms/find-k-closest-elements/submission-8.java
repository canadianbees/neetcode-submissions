class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int left_ptr = 0;
        int right_ptr = arr.length  - k - 1;
        int first_true = arr.length - k;

        while(left_ptr <= right_ptr){
            int mid = (right_ptr+left_ptr) / 2;

            if(x - arr[mid] > arr[mid + k] - x){
                left_ptr = mid + 1;
            }

            else{

                first_true = mid;
                right_ptr = mid - 1;
            }
        }

        int[] window = Arrays.copyOfRange(arr, first_true, first_true+k);
        List<Integer> result = new ArrayList<>();

        for(int num: window){
            result.add(num);
        }

        return result;
    }
}