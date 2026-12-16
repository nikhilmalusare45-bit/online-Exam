package com.onlineexam;

import java.io.IOException; import java.sql.*; import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*;
@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    protected void service(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{if(Auth.userId(q)==null||Auth.admin(q)){s.sendRedirect(q.getContextPath()+"/login");return;}super.service(q,s);}
    protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{try(Connection c=Db.get();PreparedStatement p=c.prepareStatement("SELECT id,score,total,submitted_at FROM results WHERE user_id=? ORDER BY submitted_at DESC")){p.setInt(1,Auth.userId(q));try(ResultSet r=p.executeQuery()){java.util.List<String[]> list=new java.util.ArrayList<>();while(r.next())list.add(new String[]{String.valueOf(r.getInt(1)),String.valueOf(r.getInt(2)),String.valueOf(r.getInt(3)),r.getTimestamp(4).toString()});q.setAttribute("results",list);}q.setAttribute("questionCount",new QuestionDao().all(false).size());q.getRequestDispatcher("/WEB-INF/views/student.jsp").forward(q,s);}catch(Exception e){throw new ServletException(e);}}
}
