package com;

import java.io.*;
public class AverageMarks
{
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new FileReader("students.csv"));
        String line;
        int sum=0;
        int count=0;
        br.readLine();
        while((line=br.readLine())!=null){
            String[] data=line.split(",");
            sum+=Integer.parseInt(data[2]);
            count++;
        }
        br.close();
        System.out.println("Average="+(sum/count));
    }
}
