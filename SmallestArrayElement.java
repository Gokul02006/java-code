class SmallestArrayElement {
    public static void main(String[] args) {
        int[] arr = {25, 10, 50, 5, 30};

        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("Smallest Element: " + smallest);
    }
}
