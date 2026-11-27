package Recurtion;

import java.util.HashSet;

public class unique_substring {

    public static void substr(String str,int index,String newString,HashSet<String>set){

        if (index == str.length()) {
            if(set.contains(newString)){
                return ;
            }
            else{
            System.out.println(newString);
            set.add(newString);
            return;
            }
        }

        char currString = str.charAt(index);


        substr(str, index+1, newString+currString,set);
        
        substr(str, index+1, newString,set);
    }

    public static void main(String[] args) {

        String str = "aaa";
        HashSet<String> set = new HashSet <>() ;

        substr(str, 0, "",set);

    }
}
