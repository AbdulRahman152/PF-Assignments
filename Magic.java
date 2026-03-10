import java.util.Scanner;
public class Magic{

    public static void main(String[] args) {
        Scanner inp = new Scanner (System.in);

        System.out.println("Enter dimension of the square matrix= ");
        int m = inp.nextInt();

        int[][] matrix = new int[m][m];

        System.out.println("Enter elements of the matrix= ");
        for(int r = 0 ; r<m ; r++){
            for(int c = 0 ; c < m ; c++){
                matrix[r][c] = inp.nextInt();
            }
        }

        int mSum = 0;
        
        for(int c = 0; c < m; c++){
            mSum += matrix[0][c];
        }

        boolean magSq = true;
        
        for( int r = 0; r<m; r++){
            int rowSum = 0;
            for(int c = 0 ; c<m ; c++){
                rowSum += matrix[r][c];
            }
                if(rowSum !=mSum){
                    magSq = false;
                }
        }

        for( int c = 0; c<m; c++){
            int colSum = 0;
            for(int r = 0 ; r<m ; r++){
                colSum += matrix[r][c];
            }
                if(colSum !=mSum){
                    magSq = false;
                }
        }

        int diag1 = 0;
        int diag2 = 0;

        for(int r = 0; r<m; r++){
            diag1 += matrix[r][r];
            diag2 += matrix[r][m-1-r];
        }

        if(diag1 != mSum || diag2 != mSum){
            magSq = false;
        }

        if(magSq){
            System.out.println("It's a Magic Square!");
        }
        else{
            System.out.println("It's not a Magic Square!");

        }


    }
}