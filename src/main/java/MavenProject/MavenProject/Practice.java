package MavenProject.MavenProject;

public class Practice {

	public static void main(String[] args) {
		
		String s= "I am learning Automation Testing";

        int vowels=0;
		int consonants=0;

        for (int i=0; i<s.length();i++) {
            char ch=s.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                    vowels = vowels+1;  
                else
                    consonants=consonants+1;
            }
        System.out.println(vowels);
        System.out.println(consonants);
        }

        
	}
	

