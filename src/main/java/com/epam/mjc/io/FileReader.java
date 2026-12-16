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
                if(s.contains("\r\n")){
                    data.append(s);
                    s = "";
                }
            }
        }
        catch(Exception e){

        }
        System.out.println(data);
        String[] raws = data.toString().split(System.lineSeparator());
        System.out.println(Arrays.toString(raws));
        Profile profile = new Profile();
        profile.setName(raws[0]);
        profile.setAge(Integer.valueOf(raws[1]));
        profile.setEmail(raws[2]);
        profile.setPhone(Long.valueOf(raws[3]));
        System.out.println(profile);
        return profile;
    }
}
