// Square Root of Sum of Squares of all the elements in the matrix

class NORM {
    public static void main(String...a) {
        int[][] matrix = {{3, 4, 5,}, {6, 7, 8}, {10, 20, 30}};
        int sum = 0;
        for (int[] ints : matrix) {
            for (int j = 0; j < matrix.length; j++) {
                sum += ints[j] * ints[j];
            }
        }
        System.out.println("Square root: "+ Math.sqrt(sum));
    }
}