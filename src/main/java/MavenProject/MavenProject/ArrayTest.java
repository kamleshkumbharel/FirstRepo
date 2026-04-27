package MavenProject.MavenProject;

public class ArrayTest {

	public static void main(String[] args) {
		
		int a[]= {1,0,4,0,3};		
		int index = 0; //1,2,3

        for(int i=0;i<a.length;i++){
            if(a[i] != 0){
                a[index++] = a[i];//1,2,3,-,-
            }
        }

        while(index < a.length){
            a[index++] = 0;
        }
        for(int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }

	}

}
