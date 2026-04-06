import java.util.Scanner;
class Quiz{
	public static void main(String[] args) {
		 String[][] quiz = {
            {
                "Q1. Which language is platform independent?",
                "1) C",
                "2) C++",
                "3) Java",
                "4) Python"
            },
            {
                "Q2. Which keyword is used to inherit a class in Java?",
                "1) this",
                "2) super",
                "3) extends",
                "4) implements"
            },
            {
                "Q3. Which method is the entry point of Java program?",
                "1) start()",
                "2) run()",
                "3) main()",
                "4) init()"
            },
            {
                "Q4. Which data type is used to store true/false?",
                "1) int",
                "2) char",
                "3) boolean",
                "4) float"
            }
        };
        int ans[]={4,3,2,1};
        Scanner sc=new Scanner(System.in);
        int ch;
        
        
        int score=0;
        for(int i=0;i<quiz.length;i++){
        	for(int j=0;j<quiz[i].length;j++){
        		System.out.println(quiz[i][j]);
        	}
        	System.out.println("Please Enter correct one option at a time:");
        	ch=sc.nextInt();
        	if(ch==ans[i]){
        		score++;
        	}
        	// else{
        	// 	score--;
        	// }
        }
        System.out.println("Total Score:"+score);
	}
}