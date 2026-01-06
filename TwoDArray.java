public class TwoDArray{
    public static void main(String[] args){
        int [][] matrix ={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        for (int i =0; i< matrix.length;i++){
            for (int j =0; j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        // Compute the total sum of a 4×4 matrix

        int [][] array = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        int sum =0;
        for (int i=0;i<array.length;i++){
            for (int j=0; j<array[i].length;j++){
                sum +=array[i][j];
            }
            
        }
        System.out.println("sum of all elements of matrix= "+sum);

        //Find the largest and smallest element in a matrix
        int max = array[0][0];
        for (int i=0; i<array.length;i++){
            for (int j=0; j<array[i].length; j++){
                if (array[i][j]> max)
                max=array[i][j];

            }
        }
        System.out.println("largest number = "+max);

        //smallest element in a matrix
         int min = array[0][0];
         for(int i =0; i<array.length;i++){
            for (int j=0; j<array[i].length; j++){
                if(array[i][j]<min){
                    min = array[i][j];
                }

            }
         }
         System.out.println("smallest number = "+min);

         //Count how many even numbers are in the matrix
         int even =0;
         for (int i=0; i<array.length;i++){
            for( int j=0; j<array[i].length;j++){
                if(array[i][j]%2==0){
                    even +=1;
                }
            }

         }
         System.out.println("There are total of "+even+" even numbers in this array");

         //Print the sum of each row
         

         for( int i=0; i<array.length;i++){
            int sumRow =0;
            for(int j = 0; j<array[i].length;j++){
                sumRow+= array[i][j];



            }
            System.out.println("sum of row "+(i+1)+"= "+sumRow);
         }

         //Print the sum of each column.

        for(int j = 0; j<array[0].length;j++){
            int sumCol =0;
            for( int i=0; i<array.length;i++){
                sumCol+= array[i][j];
            }
            System.out.println("sum of "+(j+1)+" column = "+sumCol);

        }
        //Print the transpose of any 2×3 or 3×3 matrix.

        for (int j=0;j<array[0].length;j++){
            for (int i = 0; i<array.length;i++){
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }

        //Write a program to check if a matrix is a square matrix:(number of rows == number of columns)

         if (array.length == array[0].length){
            System.out.println("It is square matrix");
         } else{
            System.out.println("Not square matrix");
         }
    }

}