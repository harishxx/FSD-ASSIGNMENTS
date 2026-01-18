package com;

import java.util.*;
public class Collections
{
    public static void main(String[] args) {

        // Assignment 1: Store & display ArrayList
        ArrayList<String> students=new ArrayList<>();
        students.add("Ravi");
        students.add("Anita");
        students.add("Sunil");
        students.add("Priya");
        students.add("Aman");
        for(String s:students){
            System.out.println(s);
        }

        // Assignment 2: Add & remove elements
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.remove(2);
        System.out.println(numbers);

        // Assignment 3: Size of collection
        ArrayList<String> cities=new ArrayList<>();
        cities.add("Chennai");
        cities.add("Delhi");
        cities.add("Mumbai");
        System.out.println("Cities count="+cities.size());

        // Assignment 4: for-each loop
        ArrayList<String> courses=new ArrayList<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("C");
        courses.add("C++");
        courses.add("SQL");
        for(String c:courses){
            System.out.println(c);
        }

        // Assignment 5: contains()
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        if(fruits.contains("Apple")){
            System.out.println("Apple is present");
        }else{
            System.out.println("Apple not present");
        }

        // Assignment 6: HashSet unique elements
        HashSet<Integer> set=new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(10);
        set.add(30);
        System.out.println(set);

        // Assignment 7: Display HashSet
        HashSet<String> colors=new HashSet<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Black");
        for(String c:colors){
            System.out.println(c);
        }

        // Assignment 8: HashMap put & get
        HashMap<Integer,String> emp=new HashMap<>();
        emp.put(101,"Ravi");
        emp.put(102,"Anita");
        System.out.println(emp.get(101));
        System.out.println(emp.get(102));

        // Assignment 9: Display all keys & values
        HashMap<String,String> country=new HashMap<>();
        country.put("IN","India");
        country.put("US","America");
        country.put("UK","England");
        for(Map.Entry<String,String> e:country.entrySet()){
            System.out.println(e.getKey()+" "+e.getValue());
        }

        // Assignment 10: Remove entry from HashMap
        emp.remove(101);
        System.out.println(emp);

        // Assignment 11: LinkedList
        LinkedList<Integer> list=new LinkedList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        System.out.println(list);

        // Assignment 12: isEmpty()
        ArrayList<String> emptyList=new ArrayList<>();
        System.out.println(emptyList.isEmpty());

        // Assignment 13: clear()
        ArrayList<Integer> clearList=new ArrayList<>();
        clearList.add(1);
        clearList.add(2);
        clearList.clear();
        System.out.println(clearList.isEmpty());

        // Assignment 14: Wrapper class
        ArrayList<Integer> wrap=new ArrayList<>();
        wrap.add(100);
        wrap.add(200);
        wrap.add(300);
        for(Integer i:wrap){
            System.out.println(i);
        }

        // Assignment 15: Collection to Array
        ArrayList<String> langs=new ArrayList<>();
        langs.add("Java");
        langs.add("Python");
        Object[] arr=langs.toArray();
        for(Object o:arr){
            System.out.println(o);
        }
    }
}
