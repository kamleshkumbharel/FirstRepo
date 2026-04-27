package MavenProject.MavenProject;

public class ReverseText {

	public static void main(String[] args) {
		String s="I am learning Automation Testing";
		
        char[] arr = s.toCharArray();
        
        int left = 0;
        int right = arr.length - 1;

        while (left < right) { // 0< length

            // skip spaces from left
            if (arr[left] == ' ') {
                left++;
            }
            // skip spaces from right
            else if (arr[right] == ' ') {
                right--;
            }
            // swap characters
            else {
                char temp = arr[left]; // I
                arr[left] = arr[right];// g
                arr[right] = temp;// I

                left++; // indexing
                right--;// indexing
            }
        }
        System.out.print(arr);

	}

}
