package com.onlineexam;

import java.io.IOException; import java.sql.*; import javax.servlet.ServletException; import javax.servlet.annotation.WebServlet; import javax.servlet.http.*; import org.mindrot.jbcrypt.BCrypt;

@WebServlet(urlPatterns={"/login","/register","/logout"})
public class AuthServlet extends HttpServlet {
    protected void doGet(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{String path=q.getServletPath();if("/logout".equals(path)){if(q.getSession(false)!=null)q.getSession(false).invalidate();s.sendRedirect(q.getContextPath()+"/");return;}q.getRequestDispatcher("/WEB-INF/views/"+("/register".equals(path)?"register":"login")+".jsp").forward(q,s);}
    protected void doPost(HttpServletRequest q,HttpServletResponse s)throws ServletException,IOException{
        String path=q.getServletPath();String email=q.getParameter("email")==null?"":q.getParameter("email").trim().toLowerCase();String password=q.getParameter("password")==null?"":q.getParameter("password");
        try(Connection c=Db.get()){
            if("/register".equals(path)){String name=q.getParameter("name")==null?"":q.getParameter("name").trim();if(name.isEmpty()||!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")||password.length()<8){q.setAttribute("error","Enter a name, valid email, and password with at least 8 characters.");q.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(q,s);return;}
                try(PreparedStatement p=c.prepareStatement("INSERT INTO users(name,email,password_hash,role) VALUES(?,?,?,'STUDENT')",Statement.RETURN_GENERATED_KEYS)){p.setString(1,name);p.setString(2,email);p.setString(3,BCrypt.hashpw(password,BCrypt.gensalt()));p.executeUpdate();try(ResultSet r=p.getGeneratedKeys()){r.next();Auth.signIn(q,r.getInt(1),name,"STUDENT");}}s.sendRedirect(q.getContextPath()+"/student");return;
            }
            try(PreparedStatement p=c.prepareStatement("SELECT id,name,password_hash,role FROM users WHERE email=?")){p.setString(1,email);try(ResultSet r=p.executeQuery()){if(r.next()&&BCrypt.checkpw(password,r.getString("password_hash"))){Auth.signIn(q,r.getInt("id"),r.getString("name"),r.getString("role"));s.sendRedirect(q.getContextPath()+("ADMIN".equals(r.getString("role"))?"/admin":"/student"));return;}}}
            q.setAttribute("error","Email or password is incorrect.");q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q,s);
        }catch(SQLException e){q.setAttribute("error",e.getErrorCode()==1062?"An account with this email already exists.":"Could not complete the request. Check the database configuration.");q.getRequestDispatcher("/WEB-INF/views/"+("/register".equals(path)?"register":"login")+".jsp").forward(q,s);}
    }
}
