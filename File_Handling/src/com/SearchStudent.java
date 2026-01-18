package com;

import java.io.*;
public class SearchStudent
{
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new FileReader("students.csv"));
        String line;
        String search="Anita";
        br.readLine();
        while((line=br.readLine())!=null){
            String[] data=line.split(",");
            if(data[1].equalsIgnoreCase(search)){
                System.out.println(line);
            }
        }
        br.close();
    }
}
