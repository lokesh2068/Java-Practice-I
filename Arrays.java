public class Arrays{
    public static void main(String[] args){
        // Basic Array Create an array of 7 numbers and print all elements.
        int [] numbers = {5,9,14,36,4,3,11};
        for(int num :numbers){
            System.out.println(num);
        }
        

        //Create an array of 5 integers and print the sum.
        int sum = 0;
        int[] arraySum = {2,4,6,8,10};
        for(int num:arraySum){
            sum+=num;
        }
        System.out.println("Sum of elemets in array ="+sum);
    

        //Store 6 marks in an array and print the average marks.
        double Sum =0;
        double[] marks = {80,85.5,90.75,98.5,100,86};
        for(double mark:marks){
            Sum += mark;
        }
        double avg = Sum/(marks.length);
        System.out.println("your averge marks = "+avg);

        /*  Make an array of 10 numbers and print: The largest number and The smallest number */
    
        int [] number = {64,11,23,26,58,5,76,89,92,65};
        int max = number[0];
        for(int maxNum:number){
            if(maxNum>max){
                max = maxNum;
            }
        }
        

        int min = number[0];
        for(int minNum:number){
            if(minNum<min){
                min = minNum;
            }
        }
        System.out.println("Largest numbers= "+max+" \nsmallest number = "+min);

        //Count how many numbers in the array are even.
        int count =0;
        for (int even:number){
            if(even % 2 ==0){
                count ++;
            }
        }
        System.out.println("count of even numbers = "+count);

        //Print the array in reverse order.
        
        for( int i = number.length-1; i>=0; i--){
            System.out.print("\t"+ number[i]);
        }

    }
}