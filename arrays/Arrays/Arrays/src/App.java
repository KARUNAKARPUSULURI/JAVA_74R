
public class App {
    public static void main(String[] args) throws Exception {

        int[][] mat = {
            {1, 2, 3},
            {1, 2, 3},
            {1, 2, 3}
        };
        // int sum = 0;
        // for(int i = 0; i < mat.length; i++){
        //     sum = sum + mat[i][i]; 
        //     sum = sum + mat[i][mat.length - i - 1]; // 11 + 1 -> 12
        // }

        // int n = mat.length;
        // if(n % 2 == 1){
        //     sum = sum - mat[n/2][n/2]; //12 - 2 -> 10
        // }
        // System.out.println(sum);

        // for(int i = 0; i < mat.length; i++){
        //     int[] inner = mat[i];
        //     int left = 0;
        //     int right = inner.length - 1;
        //     while(left < right){
        //         int temp = inner[left];
        //         inner[left] = inner[right];
        //         inner[right] = temp;
        //         left++;
        //         right--;
        //     }
        // }
        // System.out.println(Arrays.deepToString(mat));



        // int sum = 0;
        // for(int i = 0; i < mat.length; i++){
        //     for(int j = 0; j < mat[i].length; j++){
        //         sum = sum + mat[i][j];
        //     }
        // }
        // inner loop -> outer loop -> n = 3, n = 3 -> n*n -> n^2





        // int n = mat.length;
        // for(int i = 0; i < n; i++){
        //     System.out.println(mat[i][n - 1]);
        // }





        // Users[] users = {
        //     new Users("john", 20, "HR", "123456"), 
        //     new Users("ABHI", 40, "SALES", "23412"), 
        //     new Users("JOSEPH", 40, "IT", "234")
        // };
        // String name = "jo";
        // for(int i = 0; i < users.length; i++){
        //     // System.out.println(users[i].userName.contains(name));
        //     String str = users[i].userName.toLowerCase();
        //     if (str.contains(name)) {
        //         System.out.println(users[i].userName);
        //     }
        // }

        // System.out.println(Arrays.toString(users));



        // Users user1 = new Users();
        // [{},{}]
        //int[] -> {1,2,3,4,5}
        //
        // {{1,2,3}, {4,5,6}, {7,8,9}}
        // arr[0][0] ->

        // {1,2,3,5,6,7,8} -> , k = 5->
        // int[] nums = {4,5,2,112,5,6,4,3,6,6}; //sort -> 
        // Arrays.sort(nums);
        // System.out.println("min : " + nums[0]);
        // System.out.println("max : " + nums[nums.length - 1]);
        //{2,3,4,4,5,5,6,6,6,112} -> nums[0] -> 2, nums[nums.length - 1]
        // int min = nums[0]; //2
        // int max = nums[0]; //112

        // for(int i = 0; i < nums.length; i++){ //7
        //     if(nums[i] < min){ // 6 < 2
        //         min = nums[i];
        //     }
        //     if(nums[i] > max){ //6 > 112
        //         max = nums[i];
        //     }
        // }

        // System.out.println(min);
        // System.out.println(max);

        // int i = 0; int j = nums.length - 1;

        // while(i < j){ //5 < 4
        //     int temp = nums[i];
        //     nums[i] = nums[j];
        //     nums[j] = temp;
        //     i++; 
        //     j--;
        // }
        // System.out.println(Arrays.toString(nums));
        



        // int[] res = new int[nums.length]; //[6,0,0,0,0,0,0,0,0,0]
        // int index = 0;
        // for(int i = nums.length - 1; i >= 0; i--){
        //     res[index++] = nums[i]; // nums[8] -> 6
        // }
        // System.out.println(Arrays.toString(res));
        // for(int x : res){
        //     System.out.println(x);
        // }



        // int[] count = new int[2]; //[0, 0]

        // for(int x : nums){
        //     if(x % 2 == 0){
        //         count[0]++; 
        //     }else{
        //         count[1]++;
        //     }
        // }
        // for(int x : count){
        //     System.out.println(x);
        // }



        // int sum = 0;
        // for(int x : nums){
        //     sum = sum + x;
        // }
        // System.out.println(sum);
    }
}
