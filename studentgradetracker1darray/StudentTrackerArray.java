package studentgradetracker1darray;
import java.util.*;
public class StudentTrackerArray{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("==WELCOME TO CLASS TRACKER===");

        System.out.print("\nEnter number of students: ");
        int population=sc.nextInt();

        int[] arr =new int[population];

        for(int i=0;i<arr.length;i++){
            System.out.println("Enter grade for student "+(i+1)+": ");
            arr[i]=sc.nextInt();
        }
        System.out.println("===GRADE REPORT===");
        System.out.print("\nAverage Grade: " + averageGrade(arr));
        System.out.print("\nHighest Grade: "+ highestGrade(arr));
        System.out.print("\nLowest Grade: "+ lowestGrade(arr));
        remarkCount(arr);
        curveGrade(arr);
        
    }   static double averageGrade(int[] arr){
        
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }
        double average = sum / arr.length;
        return average;

    }   static int highestGrade(int[] arr){
        int highest = arr[0];
        for(int i=0; i<arr.length;i++){
            if(arr[i] > highest ){
                highest = arr[i];
            }
        }
    return highest;
    }   static int lowestGrade(int[] arr){
        int lowest = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<lowest ){
                lowest =arr[i];
            }
        }
        return lowest;
    }   static void remarkCount(int[] arr){
        int Passing = 0;
        int Failing = 0;
        for(int i=0; i<arr.length;i++){
            if(arr[i] >= 75 ){
                Passing++;
            }
            else{
                Failing++;
            }
        }
        System.out.print("Passing: " + Passing + " | Failing: " + Failing);

    }   static void curveGrade(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
        if (arr[i] > 95) {
            System.out.println("Student " + (i + 1) + " cannot be curved (grade: " + arr[i] + ")");
        } else {
            arr[i] += 5;  // only curve if 95 and below
        }
        }  
        System.out.print("\nGrades after curve: ");
        for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
        }
    }   static void sortDescend(int[] arr){
  
        for(int i = 0; i<arr.length;i++){
            for(int j = i + 1; j<arr.length; j++){
                if(arr[i] < arr[j]){
                    int temp = arr[i];
                    arr[i]=arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.print("SORTING GRADE FROM HIGHEST TO LOWEST!");
        for(int i=0;i<arr.length;i++){
            System.out.print("GRADES: " + arr[i]+" ");
        }
    }
}