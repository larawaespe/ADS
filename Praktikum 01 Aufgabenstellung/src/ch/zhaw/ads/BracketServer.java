package ch.zhaw.ads;


public class BracketServer implements CommandExecutor {
    private ListStack stack = new ListStack();

    public boolean checkBrackets (String arg){
        boolean isCorrect = true;
        while (isCorrect && !arg.isEmpty()){
            arg = getNextBracket(arg);
            if(arg.isEmpty()) {
                isCorrect = false;
            } else if (arg.startsWith("{") || arg.startsWith("(") || arg.startsWith("[")) {
                stack.push(arg.charAt(0));
            } else {
                if (arg.startsWith("}")) {
                    String bracket = stack.pop().toString();
                    isCorrect = bracket.equals( "{");
                } else if (arg.startsWith("]")){
                    String bracket = stack.pop().toString();
                    isCorrect = bracket.equals( "[");
                } else {
                    String bracket = stack.pop().toString();
                    isCorrect = bracket.equals("(");
                }
            }
            arg = arg.substring(1);
        }

        return isCorrect;
    }

    private String getNextBracket(String arg){
        boolean hasBracket = false;
        while (!hasBracket || arg.isEmpty()){
            if(arg.startsWith("{") || arg.startsWith("(") || arg.startsWith("[") || arg.startsWith("}") || arg.startsWith(")") || arg.startsWith("]")){
                hasBracket = true;
            } else {
                arg = arg.substring(1);
            }
        }
        return arg;
    }

    @Override
    public String execute(String command) throws Exception {
        return null;
    }
}