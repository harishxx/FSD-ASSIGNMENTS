package com;

import java.io.*;
public class CountRecords
{
    public static void main(String[] args) throws Exception {
        BufferedReader br=new BufferedReader(new FileReader("students.csv"));
        String line;
        int count=0;
        br.readLine();
        while((line=br.readLine())!=null){
            count++;
        }
        br.close();
        System.out.println("Total Students="+count);
    }
}
