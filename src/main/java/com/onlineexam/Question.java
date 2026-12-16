package com.onlineexam;

public class Question {
    private int id; private String text,a,b,c,d; private int correctOption;
    public Question(int id,String text,String a,String b,String c,String d,int correctOption){this.id=id;this.text=text;this.a=a;this.b=b;this.c=c;this.d=d;this.correctOption=correctOption;}
    public int getId(){return id;} public String getText(){return text;} public String getA(){return a;} public String getB(){return b;} public String getC(){return c;} public String getD(){return d;} public int getCorrectOption(){return correctOption;}
}
