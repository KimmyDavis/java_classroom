package enums;

import java.util.Random;

enum Answers {
    NO, MAYBE, SOON, LATER, NEVER, YES
}

class Question {
    Random rand = new Random();

    Answers ask(){
        int prob = (int) (100 * rand.nextDouble());
        if(prob < 15)
            return Answers.MAYBE;
        else if(prob < 30)
            return Answers.NO;
        else if(prob < 60)
            return Answers.YES;
        else if(prob < 75)
            return Answers.LATER;
        else if(prob < 98)
            return Answers.SOON;
        else 
            return Answers.NEVER;
    }
}

public class QA {
    static void answer(Answers a){
        switch (a) {
            case NO:
                System.out.println("No");
                break;
            case NEVER:
                System.out.println("Never");
                break;
            case YES:
                System.out.println("Yes");
                break;
            case MAYBE:
                System.out.println("Maybe");
                break;
            case LATER:
                System.out.println("Later");
                break;
            case SOON:
                System.out.println("Soon");
                break;
        }
    }
    public static void main(String[] args) {
        Question myQ = new Question();
        System.out.println("Asking some questions");

        answer(myQ.ask());
        answer(myQ.ask());
        answer(myQ.ask());
        answer(myQ.ask());
        answer(myQ.ask());
    }
}
