package com.epam.mjc.io;

import java.io.*;


public class FileReader {

    public Profile getDataFromFile(File file) {
        StringBuilder data = new StringBuilder();
        try(FileInputStream stream  = new FileInputStream(file)){

            int c;
            while ((c = stream.read() )!= -1){
                data.append((char) c);
            }
        }
        catch(Exception e){

        }

        String[] raws = data.toString().split("\r\n");
        Profile profile = new Profile();
        profile.setName(raws[0].substring(6));
        profile.setAge(Integer.valueOf(raws[1].substring(5)));
        profile.setEmail(raws[2].substring(7));
        profile.setPhone(Long.valueOf(raws[3].substring(7)));
        return profile;
    }
}
