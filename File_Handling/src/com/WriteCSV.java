package com;

import java.io.*;
public class WriteCSV
{
    public static void main(String[] args) throws Exception {
        FileWriter fw=new FileWriter("students.csv");
        fw.write("id,name,marks\n");
        fw.write("101,Ravi,78\n");
        fw.write("102,Anita,85\n");
        fw.close();
        System.out.println("CSV file created");
    }
}
