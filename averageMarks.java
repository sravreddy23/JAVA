package classaiml;
import java.util.Scanner;
public class averageMarks {
	
	
	    public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        System.out.print("Enter the number of students:");
	        int students=sc.nextInt();
	        System.out.print("Enter the number of Subjects:");
	        int subjects=sc.nextInt();
	        int arr[][]=new int[students][subjects];
	        for(int i=0;i<students;i++){
	            System.out.println("Enter the marks for Student "+(i+1)+":");
	            for(int j=0;j<subjects;j++){
	                System.out.print("Subject "+(j+1)+":");
	                arr[i][j]=sc.nextInt();
	            }
	        }
	        System.out.println("Student average");
	        for(int i=0;i<students;i++){
	            double sum=0;
	            for(int j=0;j<subjects;j++){
	                sum += arr[i][j];
	            }
	            double avg=sum/subjects;
	            System.out.println("Student "+(i+1)+" average is:"+avg);
	        }
	        sc.close();
	    }
	}

