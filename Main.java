public class Main { // commit 1
    public static void main(String[] args) { // commit 1
        long totalCount = 10; // commit 1, commit 3, commit 7
		String ui = "theme=dark; menu=left"; // commit 2, commit 4, commit 9
		String mode = "mode=training"; // commit 5
		String role = "role=student"; // commit 8
		String version = "version=1.0"; // commit 10
		String result = "result=completed"; // commit 11
		System.out.println(totalCount); // commit 2, commit 7
		System.out.println(ui); // commit 2
		System.out.println(mode); // commit 5
		printSeparator(); // commit 6
		System.out.println(role); // commit 8
		System.out.println(version); // commit 10
		System.out.println(result); // commit 11
    } // commit 1
	
	    private static void printSeparator() { // commit 6
        System.out.println("---"); // commit 6
    }
} // commit 1