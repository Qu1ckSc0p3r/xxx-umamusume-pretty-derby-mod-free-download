import java.util.List;

public class InsertionSort implements Sorting<Integer>{
    @Override
    public void sort(List<Integer> nums) {

        int listSize = nums.size();
        for (int i = 0; i < listSize; i++) {
            int current = nums.get(i);
            for (int j = i; j >= 0; j--) {
                if (nums.get(j) > current) {
                    nums.set(j + 1, nums.get(j));
                    nums.set(j, current);
                }
            }
        }


    }
}
