import java.util.Stack;
public class HTMLValidator {

    public static boolean isValidHTML(String html) {
        Stack<String> stack = new Stack<>();
        int i=0;
        while (i<html.length()) {
            if (html.charAt(i)=='<') {
                int end=html.indexOf('>',i);
                if (end==-1){
                    return false;
                }
                String tag=html.substring(i + 1,end);
                if (tag.length()>0 && tag.charAt(tag.length()-1)=='/') {
                    i=end+1;
                    continue;
                }
                if (tag.length()>0 && tag.charAt(0)=='/') {
                    String tagName=tag.substring(1);
                    if (stack.isEmpty()) {
                        return false;
                    }
                    String lastOpened=stack.pop();
                    if (!lastOpened.equals(tagName)) {
                        return false;
                    }
                }
                else {
                    int spaceIndex=tag.indexOf(' ');
                    if (spaceIndex!=-1) {
                        stack.push(tag.substring(0,spaceIndex));
                    } else {
                        stack.push(tag);
                    }
                }
                i = end + 1;
            } else {
                i++;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String tag1 = "<html><body><h1>HI</h1></body></html>";
        String tag2 = "<html><body><h1>Hello</body></h1></html>";
        String tag3 = "<html><body><br/></body></html>";

        System.out.println("Tag1✅:"+isValidHTML(tag1));
        System.out.println("Tag2❌:"+isValidHTML(tag2));
        System.out.println("Tag3:"+isValidHTML(tag3));
    }
}
