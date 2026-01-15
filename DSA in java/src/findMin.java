public class findMin {
    public static int min(int[] a){
        int n = a.length;
        int st =0, end = n-1;
        int ans = -1;
        while (st <= end){

            int mid = st +(end -st)/2;
            if (a[mid] > a[n-1]){
                st = mid + 1;
            }else { // a[mid] <= a[end]
                ans = mid;
                end = mid -1;

            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] a = {4,5,6,7,8,9,1,2,3};
        System.out.println(min(a));
    }
}
