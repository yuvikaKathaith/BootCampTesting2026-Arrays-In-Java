package Arrays;

public class Two_Dimensional_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int StudentID[][] = new int[2][2];
		
		StudentID[0][0] = 1102221001;
		StudentID[0][1] = 1102221002;
		StudentID[1] [0]= 1102221003;
		StudentID[1][1] = 1102221009;
		
		
		int ArraySize = StudentID.length;
		
		for (int i= 0; i < ArraySize; i++) {
			
			for (int j= 0; j < StudentID.length; j++) {
				System.out.println("Student ID is :" + StudentID[i][j]);

			}
		}
			

	}

}