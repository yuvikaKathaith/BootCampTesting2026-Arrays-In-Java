package Arrays;

public class Single_Dimension_ArrayWithLoop {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			int StudentID[] = new int[5];
			StudentID[0] = 1102221001;
			StudentID[1] = 1102221002;
			StudentID[2] = 1102221003;
			StudentID[3] = 1102221009;
			StudentID[4] = 1102221008;
			
			int ArraySize = StudentID.length;
			

			System.out.println("Length of the array is:" + ArraySize);
			
			for (int i= 0; i < ArraySize; i++) {
				
			System.out.println("Student ID is :" + StudentID[i]);
			

		}

	}


}