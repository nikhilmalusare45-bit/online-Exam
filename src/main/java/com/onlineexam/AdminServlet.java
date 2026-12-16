package com.onlineexam;

import java.io.IOException; import javax.servlet.*; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*;
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private final QuestionDao dao=new QuestionDao();
    protected void service(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{if(!Auth.admin(q)){s.sendRedirect(q.getContextPath()+"/login");return;}super.service(q,s);}
    protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{try{String edit=q.getParameter("edit");q.setAttribute("editing",edit==null?null:dao.find(Integer.parseInt(edit)));q.setAttribute("questions",dao.all(true));q.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(q,s);}catch(Exception e){throw new ServletException(e);}}
    protected void doPost(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{try{String action=q.getParameter("action");if("delete".equals(action))dao.delete(Integer.parseInt(q.getParameter("id")));else{String text=q.getParameter("text"),a=q.getParameter("a"),b=q.getParameter("b"),c=q.getParameter("c"),d=q.getParameter("d");int answer=Integer.parseInt(q.getParameter("answer"));if(text==null||text.trim().isEmpty()||a==null||a.trim().isEmpty()||b==null||b.trim().isEmpty()||c==null||c.trim().isEmpty()||d==null||d.trim().isEmpty()||answer<1||answer>4)throw new IllegalArgumentException();String raw=q.getParameter("id");dao.save(raw==null||raw.isEmpty()?null:Integer.valueOf(raw),text.trim(),a.trim(),b.trim(),c.trim(),d.trim(),answer);}s.sendRedirect(q.getContextPath()+"/admin");}catch(Exception e){q.setAttribute("error","Please complete every field and choose a correct option.");doGet(q,s);}}
}
