package multithreading;

class MatrixMultiplier extends Thread {
    private int[][] A, B, C;
    private int row;  // Row this thread will compute

    public MatrixMultiplier(int[][] A, int[][] B, int[][] C, int row) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.row = row;
    }

    @Override
    public void run() {
        int colsB = B[0].length;
        int colsA = A[0].length;

        for (int j = 0; j < colsB; j++) {
            int sum = 0;
            for (int k = 0; k < colsA; k++) {
                sum += A[row][k] * B[k][j];
            }
            synchronized (C) {  // synchronized write
                C[row][j] = sum;
            }
        }
    }
}
