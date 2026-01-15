public class RotatedShortedArray {
    static int findNumber(int[] a, int target){

        int n = a.length;
        int st = 0, end = n-1;
        while (st <= end){
            int mid = st + (end-st)/2;
            if (target == a[mid] ){
                return mid;
            }else {
                if (a[mid] < a[n-1]){ // mid to end is shorted
                    if (target > a[mid] && target <= a[end]){
                        st = mid + 1;
                        } else {
                        end = mid -1;
                    }
                    } else { // st to end is shorted
                    if (target >= a[st] && target < a[mid]){
                        end = mid -1;
                    }else {
                        st = mid +1;
                    }
                }
                }
            }

        return -1;
    }

    static int findNumber_(int[] a, int target){

        int n = a.length;
        int st = 0, end = n-1;
        while (st <= end){
            int mid = st + (end-st)/2;
            if (target == a[mid] ){
                return mid;
            } else if (a[st] == a[mid] && a[mid] == a[end]) {
                st++;
                end--;
            } else {
                if (a[mid] <= a[n-1]){ // mid to end is shorted
                    if (target > a[mid] && target <= a[end]){
                        st = mid + 1;
                    } else {
                        end = mid -1;
                    }
                } else { // st to end is shorted
                    if (target >= a[st] && target < a[mid]){
                        end = mid -1;
                    }else {
                        st = mid +1;
                    }
                }
            }
        }

        return -1;
    }
    public static void main(String[] args) {
//        int [] a= {3,4,5,6,1,2};
//        int target = 5;
//        System.out.println(findNumber(a,target));
        int[] x = {1,1,1,2,2,3,1};
        int target = 2;
        System.out.println(findNumber_(x,target));

    }
}
