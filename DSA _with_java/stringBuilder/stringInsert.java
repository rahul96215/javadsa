package stringBuilder;

public class stringInsert {
    public static void main(String args[]){
        StringBuilder  sb  = new StringBuilder("Rahul");
        System.out.println(sb);

        sb.insert(0,'P');
        System.out.println(sb);

        sb.delete(0,1);
        System.out.println(sb);
    }
    
}
