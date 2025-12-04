package string;

public class compareString {
    public static void main(String args[]){
        String name1 = "Rahul Maurya";
        String name2 = "rahul maurya";

        // 1  s1 > s2 : +ve value 
        // 2  s1 == s2 : 0
        // 3  s1 < s2 :  -ve value

        //if(name1.compareTo(name2) == 0){
        //    System.out.println("String are equal");
        // } else {
        //    System.out.println("String are not equal");
        //  }

        //   if(name1 == name2){
        //    System.out.println("String are equal");
        //   } else {
        //    System.out.println("String are not equal");
        //   }


        if(new String("Rahul") == new String("Rahul")) {
             System.out.println("String are equal");
        } else {
            System.out.println("String are not equal");

    }
    
}
}