
public class BinarySearch {
    public static boolean binarySearch(int[] a, int target){
        int n =a.length;
        int st = 0 , end = n-1;
        while (st <= end) {
            int mid = (st + end) / 2;
            if (target == a[mid]){
                return true;
            } else if (target < a[mid]) {
                end = mid-1;
            }else {
                st = mid + 1;
            }
        }
        return false;
    }

    public static boolean recursiveBinarySearch(int[] a,int st, int end, int target){
        if (st > end) return false;
        int mid = (st + end)/2;
        if (target == a[mid]){
            return true;
        } else if (target > a[mid]){
            return recursiveBinarySearch(a,mid+1,end,target);
        }else {
            return recursiveBinarySearch(a,st,mid-1,target);
        }
    }
    public static void main(String[] args) {
       int[] a = {1,2,3,4,5,6,7,8};
       int target = 0;
       while (target != 10) {
           System.out.println(binarySearch(a, target));
           System.out.println(recursiveBinarySearch(a, 0, a.length - 1, target));
           System.out.println();
           target++;
       }
    }
}