package stringBuilder;

public class append {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("R");
        sb.append("a");  // str + "a";
        sb.append("h");  // str + "h";
        sb.append("u");  // str + "u";
        sb.append("l");  // str + "l";
        System.out.println(sb);
        System.out.println(sb.length());
    }
    
}
