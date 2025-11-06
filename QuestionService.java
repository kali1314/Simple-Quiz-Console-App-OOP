import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new Question(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new Question(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new Question(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new Question(5, "size of boolean", "1", "2", "4", "8", "1");
    }

    public void playQuiz() {
        int id = 0;
        for (Question q: questions) {
            System.out.println("Question no " + q.getId() + ": " + q.getQuestion());
            System.out.println(q.getOpt1() + " " + q.getOpt2() + " " + q.getOpt3() + " " + q.getOpt4());  
            System.out.print("Enter your answer: "); 
            Scanner scan = new Scanner(System.in);   
            selection[id++] = scan.nextLine();      
        }
    }

    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];
            String actualAnswer = q.getAnswer();
            String userAnswer = selection[i];
            if (actualAnswer.equals(userAnswer)) {
                score++;
            }
        }
        System.out.println("Your score is : " + score + " out of " + questions.length);
    }
}