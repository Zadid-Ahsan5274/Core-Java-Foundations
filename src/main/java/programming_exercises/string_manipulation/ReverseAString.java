package programming_exercises.string_manipulation;

public class ReverseAString {
    public static void reverse(String str){
        char[] chars = str.toCharArray();
        String reversed = "";
        for(int i = chars.length-1;i>=0;i--){
            reversed = reversed + chars[i];
        }
        System.out.println("Reversed String: "+reversed);
    }

    public static void main(String[]args){
        reverse("Hello Welcome to the world of marvel comics");
    }
}
