public class Binary {
    static void main(String[] args) {
        int[] a ={3,9,0,74,12};
        int target = 0;
        System.out.println(LinearSearch(a,target));
    }
    static int LinearSearch(int[] a,int target){
        int start=0;
        int end=a.length-1;
        while (start<=end){
            int mid = (start+(end-start))/2;
            if (a[mid]>target){
                end=mid-1;
            } else if(a[mid]<target){
                start=mid+1;
            } else
                return mid;

        }
        return 1;
    }
}
