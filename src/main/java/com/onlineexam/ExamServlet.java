package com.onlineexam;

import java.io.IOException; import java.sql.*; import java.util.*; import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*;
@WebServlet("/exam")
public class ExamServlet extends HttpServlet {
    private final QuestionDao dao=new QuestionDao();
    protected void service(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{if(Auth.userId(q)==null||Auth.admin(q)){s.sendRedirect(q.getContextPath()+"/login");return;}super.service(q,s);}
    protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{try{if(dao.all(false).isEmpty()){q.setAttribute("error","The exam is not available yet. Please check back later.");q.getRequestDispatcher("/WEB-INF/views/student.jsp").forward(q,s);return;}q.setAttribute("questions",dao.all(false));q.getRequestDispatcher("/WEB-INF/views/exam.jsp").forward(q,s);}catch(Exception e){throw new ServletException(e);}}
    protected void doPost(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{try{List<Question> questions=dao.all(true);if(questions.isEmpty())throw new IllegalStateException("No questions");Map<Integer,Integer> chosen=new HashMap<>();int score=0;for(Question x:questions){String v=q.getParameter("q"+x.getId());if(v!=null){int option=Integer.parseInt(v);if(option<1||option>4)throw new IllegalArgumentException("Invalid answer");chosen.put(x.getId(),option);if(option==x.getCorrectOption())score++;}}
        try(Connection c=Db.get()){c.setAutoCommit(false);try(PreparedStatement p=c.prepareStatement("INSERT INTO results(user_id,score,total) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setInt(1,Auth.userId(q));p.setInt(2,score);p.setInt(3,questions.size());p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){r.next();int id=r.getInt(1);try(PreparedStatement a=c.prepareStatement("INSERT INTO answers(result_id,question_id,selected_option) VALUES(?,?,?)")){for(Question x:questions){Integer v=chosen.get(x.getId());a.setInt(1,id);a.setInt(2,x.getId());a.setInt(3,v==null?0:v);a.addBatch();}a.executeBatch();}c.commit();q.getSession().setAttribute("lastResultId",id);}}catch(Exception ex){c.rollback();throw ex;}}
        s.sendRedirect(q.getContextPath()+"/result");}catch(Exception e){throw new ServletException(e);}}
}
