package com.onlineexam;

import java.sql.*; import java.util.*;

public class QuestionDao {
    public List<Question> all(boolean includeAnswer) throws SQLException {
        List<Question> out=new ArrayList<>(); String sql="SELECT id,question_text,option_a,option_b,option_c,option_d,correct_option FROM questions ORDER BY id";
        try(Connection c=Db.get();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){while(r.next())out.add(new Question(r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6),includeAnswer?r.getInt(7):0));} return out;
    }
    public Question find(int id)throws SQLException{try(Connection c=Db.get();PreparedStatement p=c.prepareStatement("SELECT * FROM questions WHERE id=?")){p.setInt(1,id);try(ResultSet r=p.executeQuery()){return r.next()?new Question(r.getInt("id"),r.getString("question_text"),r.getString("option_a"),r.getString("option_b"),r.getString("option_c"),r.getString("option_d"),r.getInt("correct_option")):null;}}}
    public void save(Integer id,String text,String a,String b,String c,String d,int answer)throws SQLException{
        String sql=id==null?"INSERT INTO questions(question_text,option_a,option_b,option_c,option_d,correct_option) VALUES(?,?,?,?,?,?)":"UPDATE questions SET question_text=?,option_a=?,option_b=?,option_c=?,option_d=?,correct_option=? WHERE id=?";
        try(Connection con=Db.get();PreparedStatement p=con.prepareStatement(sql)){p.setString(1,text);p.setString(2,a);p.setString(3,b);p.setString(4,c);p.setString(5,d);p.setInt(6,answer);if(id!=null)p.setInt(7,id);p.executeUpdate();}
    }
    public void delete(int id)throws SQLException{try(Connection c=Db.get();PreparedStatement p=c.prepareStatement("DELETE FROM questions WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
}
