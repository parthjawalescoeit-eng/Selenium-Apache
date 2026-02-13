package org.example;

import java.util.LinkedHashSet;
import java.util.Set;

public class Exmplecoding {

        public static void main(String [] args){

            Set<Character> st=new LinkedHashSet<>();
            String demo="aabbccxxddseerrtrg";

            StringBuilder sb=new StringBuilder();
            for(char c:demo.toCharArray()){

                st.add(c);
            }

            for(char ch:st){
                sb.append(ch);
            }
            System.out.println(sb.toString());
        }
}
