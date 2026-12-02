package classIntro;

class Stack{
    int stackArray[] = new int[10];
    int tos;

    // init stack
    Stack(){
        tos = -1;
    }

    void push(int val){
        if(tos == 9){
            System.out.println("Stack full.");
        } else {
            stackArray[++tos] = val;
        }
    }

    int pop(){
        if(tos < 0){
            System.out.println("Stack underflow.");
            return 0;
        } else {
            return stackArray[tos--];
        }
    }
}

public class StackTest {
    public static void main(String[] args) {
        
    }
}
