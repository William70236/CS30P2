package mastery;

public class ternarysearch {
	public static void main(String[] args) 
	{
	    int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
	    int target = 23;

	    int binaryResult = binarySearch(numbers, 0, numbers.length - 1, target);
	    int ternaryResult = ternarySearch(numbers, 0, numbers.length - 1, target);

	    System.out.println("Binary Search Index: " + binaryResult);   // Outputs 5
	    System.out.println("Ternary Search Index: " + ternaryResult); // Outputs 5
	}

    public static int binarySearch(int[] items, int start, int end, int goal) {
        if (start > end) {
            return -1;
        } else {
            int mid = start + (end - start) / 2;
            if (goal == items[mid]) {
                return mid;
            } else if (goal < items[mid]) {
                return binarySearch(items, start, mid - 1, goal);
            } else {
                return binarySearch(items, mid + 1, end, goal);
            }
        }
    }


    public static int ternarySearch(int[] items, int start, int end, int goal) {
        if (start > end) {
            return -1;
        } else {
            int point1 = start + (end - start) / 3;
            int point2 = end - (end - start) / 3;

            if (goal == items[point1]) {
                return point1;
            } else if (goal < items[point1]) {
                return ternarySearch(items, start, point1 - 1, goal);
            } else if (goal == items[point2]) {
                return point2;
            } else if (goal < items[point2]) {
                return ternarySearch(items, point1 + 1, point2 - 1, goal);
            } else {
                return ternarySearch(items, point2 + 1, end, goal);
            }
        }
    }
}
