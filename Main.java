public class Main { // commit 1
    public static void main(String[] args) { // commit 1
        long count = 10; // commit 1, commit 3
		String ui = "theme=dark; menu=top"; // commit 2, commit 4
		String mode = "mode=training"; // commit 5
		System.out.println(count); // commit 2
		System.out.println(ui); // commit 2
		System.out.println(mode); // commit 5
    } // commit 1
} // commit 1