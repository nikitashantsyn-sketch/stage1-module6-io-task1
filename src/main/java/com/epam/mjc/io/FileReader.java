package com.epam.mjc.io;

import java.io.*;
import java.util.logging.Logger;


public class FileReader {

    public Profile getDataFromFile(File file) {
        StringBuilder data = new StringBuilder();
        try(FileInputStream stream  = new FileInputStream(file)){
            StringBuilder s = new StringBuilder();
            int c;
            while ((c = stream.read() )!= -1){
                s.append((char) c);
                if(s.toString().equals("Name: ") || s.toString().equals("Age: ") || s.toString().equals("Email: ") || s.toString().equals("Phone: ")){
                    s = new StringBuilder();
                }
                if(s.toString().contains(System.lineSeparator())){
                    data.append(s);
                    s = new StringBuilder();
                }
            }
        }
        catch(Exception e){
           throw new RuntimeException(e.toString());
        }
        Profile profile = new Profile();
        String[] raws = data.toString().split(System.lineSeparator());
        profile.setName(raws[0]);
        profile.setAge(Integer.valueOf(raws[1]));
        profile.setEmail(raws[2]);
        profile.setPhone(Long.valueOf(raws[3]));
        return profile;
    }
}
