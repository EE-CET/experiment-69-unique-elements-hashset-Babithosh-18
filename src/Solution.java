import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // TODO: Read the integer N
        
        // TODO: Create a HashSet to store the integers
        
        // TODO: Loop N times to read the integers and add them to the HashSet
        
        // TODO: Iterate through the HashSet and print the unique numbers (space-separated)

	int N=sc.nextInt();
	Set<Integer>set=new LinkedHashSet<>();
	for(int i=0;i<N;i++){
	
	set.add(sc.nextInt());
	  }

	for(int num : set){

	System.out.println(num + " ");

	}
        
        sc.close();
    }
}
