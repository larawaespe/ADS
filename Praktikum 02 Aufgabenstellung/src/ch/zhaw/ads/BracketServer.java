package ch.zhaw.ads;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BracketServer implements CommandExecutor {
    private ListStack stack = new ListStack();
    private String text;
    private List<String> allowedBrackets = new ArrayList<>();

    public BracketServer() {
        allowedBrackets.add("(");
        allowedBrackets.add(")");
        allowedBrackets.add("{");
        allowedBrackets.add("}");
        allowedBrackets.add("[");
        allowedBrackets.add("]");
        allowedBrackets.add("<");
        allowedBrackets.add(">");
        allowedBrackets.add("/*");
        allowedBrackets.add("*/");
    }

    public boolean checkBrackets (String arg){
        text = arg;
        stack.removeAll();
        String bracket = "";
        boolean isCorrect = true;
        while (isCorrect && !text.isEmpty()){
            bracket = getNextBracket();
            if(bracket.isEmpty()) {
                isCorrect = false;
            } else if (bracket.equals("{") || bracket.equals("(") || bracket.equals("[") || bracket.equals("<") || bracket.equals("/*")) {
                stack.push(bracket);
            } else {
                if (!stack.isEmpty()) {
                    if (bracket.equals("}")) {
                        String stackBracket = stack.pop().toString();
                        isCorrect = stackBracket.equals("{");
                    } else if (bracket.equals("]")) {
                        String stackBracket = stack.pop().toString();
                        isCorrect = stackBracket.equals("[");
                    } else if (bracket.equals(")")){
                        String stackBracket = stack.pop().toString();
                        isCorrect = stackBracket.equals("(");
                    }
                    else if (bracket.equals(">")){
                        String stackBracket = stack.pop().toString();
                        isCorrect = stackBracket.equals("<");
                    } else {
                        String stackBracket = stack.pop().toString();
                        isCorrect = stackBracket.equals("/*");
                    }
                } else {
                    isCorrect = false;
                }
            }
        }
        if(!stack.isEmpty()){
            isCorrect = false;
        }
        return isCorrect;
    }

    private String getNextBracket(){
        int index = text.length() + 1;
        String nextBracket = "";
        for (String bracket: allowedBrackets) {
            int bracketIndex = text.indexOf(bracket);
            if(bracketIndex < index && bracketIndex != -1){
                index = bracketIndex;
                nextBracket = bracket;
            }
        }
        int endIndex = index + nextBracket.length();
        String returnBracket = text.substring(index, endIndex);
        text = text.substring(endIndex);
        return returnBracket;
    }

    @Override
    public String execute(String command) throws Exception {
        return null;
    }
}