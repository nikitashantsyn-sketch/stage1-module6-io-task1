package com.epam.mjc.io;

import java.io.*;
import java.util.Arrays;


public class FileReader {

    public Profile getDataFromFile(File file) {
        StringBuilder data = new StringBuilder();
        try(FileInputStream stream  = new FileInputStream(file)){
            String s = "";
            int c;
            while ((c = stream.read() )!= -1){
                s += ((char) c);
                if(s.equals("Name: ") || s.equals("Age: ") ||s.equals("Email: ") ||s.equals("Phone: ")){
                    s="";
                }
                if(s.contains(System.lineSeparator())){
                    data.append(s);
                    s = "";
                }
            }
        }
        catch(Exception e){

        }
        Profile profile = new Profile();
        try {
            String[] raws = data.toString().split(System.lineSeparator());
            profile.setName(raws[0]);
            profile.setAge(Integer.valueOf(raws[1]));
            profile.setEmail(raws[2]);
            profile.setPhone(Long.valueOf(raws[3]));
        }
        catch (Exception e){
            return profile;
        }

        return profile;
    }
}
