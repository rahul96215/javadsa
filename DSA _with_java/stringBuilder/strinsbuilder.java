package stringBuilder;

public class strinsbuilder {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("Rahul");
        System.out.println(sb);

        // char at index 0
        System.out.println(sb.charAt(0));

        // set char at index 0
        sb.setCharAt(0,'p');
        System.out.println(sb);

        }
    
}
