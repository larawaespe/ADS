package ch.zhaw.ads;

public class WellformedXmlServer implements CommandExecutor{
    private ListStack stack = new ListStack();
    private String text;

    public boolean checkWellformed(String arg){
        text = arg;
        boolean isCorrect = true;
        String token = "";
        while (!text.isEmpty() && isCorrect){
            token = getNextToken();
            if(token.isEmpty() && !stack.isEmpty()) {
                isCorrect = false;
            }else if (!token.startsWith("</")) {
                if(!token.endsWith("/>")) {
                    stack.push(token);
                }
            } else  {
                if (!stack.isEmpty()) {
                    String startToken = stack.pop().toString();
                    token = token.replace("/", "");
                    if (startToken.contains(" ")) {
                        token = token.replace(">", "");
                        startToken = startToken.substring(0, startToken.indexOf(" "));
                    }
                    isCorrect = startToken.equals(token);
                } else {
                    isCorrect = false;
                }
            }
        }
        if (!stack.isEmpty()){
            isCorrect = false;
        }
        stack.removeAll();
        return isCorrect;
    }

    private String getNextToken(){
        int startIndex = text.indexOf("<");
        int endIndex = text.indexOf(">");
        if(startIndex == -1 || endIndex == -1){
            text = "";
            return "";
        }
        String textRet = text.substring(startIndex, ++endIndex);
        text = text.substring(endIndex);
        return textRet;
    }

    @Override
    public String execute(String command) throws Exception {
        return null;
    }
}
