package strings;

public class String_builder {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Tony");

        sb.charAt(3);
        sb.length();
        sb.append("stark");
        System.out.println(sb);

        // sb.setCharAt(4,' ');
        sb.insert(4,' ');
        System.out.println(sb);
        
    }
    
    }
    

