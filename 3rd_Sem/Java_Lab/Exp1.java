package OOPS;

public class Exp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		if(args.length!=1) {
			System.out.println("Using: Java matrix Addition N");
			System.exit(1);
		}
		int N=Integer.parseInt(args[0]);
		if(N<=0) {
			System.out.println("N must be a positive integer.");
			System.exit(1);
		}
		int[][] matrixA=new int[N][N];
		int[][] matrixB=new int[N][N];
		int[][] result=new int[N][N];
		
		fileMatrix(matrixA,N);
		fileMatrix(matrixB,N);
		
		addMatrix(matrixA,matrixB,result,N);
		
		System.out.println("Matrix A: ");
		printMatrix(matrixA);
		System.out.println("Matrix B: ");
		printMatrix(matrixB);
		System.out.println("Result Of Matrix Addition: ");
		printMatrix(result);
	}
	public static void fileMatrix(int[][] matrix, int N) {
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				matrix[i][j]=i+j;
			}
		}
	}
	public static void addMatrix(int[][] A, int[][] B, int[][] result, int N) {
		for(int i=0; i<N; i++) {
			for(int j=0; j<N; j++) {
				result[i][j]=A[i][j]+B[i][j];
			}
		}
	}
	public static void printMatrix(int[][] matrix) {
		for(int[] row:matrix) {
			for(int value:row) {
				System.out.print(value+" ");
			}
			System.out.println();
		}
	}

}
