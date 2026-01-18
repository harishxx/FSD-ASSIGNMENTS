package com;

import java.io.*;
public class ValidateCSV
{
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new FileReader("students.csv"));
        String line;
        br.readLine();
        while((line=br.readLine())!=null){
            String[] data=line.split(",");
            try{
                int marks=Integer.parseInt(data[2]);
                System.out.println(line);
            }catch(NumberFormatException e){
            }
        }
        br.close();
    }
}
