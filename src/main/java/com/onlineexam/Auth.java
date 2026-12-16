package com.onlineexam;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public final class Auth {
    private Auth() {}
    public static Integer userId(HttpServletRequest req) { Object v=req.getSession(false)==null?null:req.getSession(false).getAttribute("userId"); return v instanceof Integer?(Integer)v:null; }
    public static boolean admin(HttpServletRequest req) { return "ADMIN".equals(req.getSession(false)==null?null:req.getSession(false).getAttribute("role")); }
    public static void signIn(HttpServletRequest req,int id,String name,String role) { HttpSession old=req.getSession(false); if(old!=null)old.invalidate(); HttpSession s=req.getSession(true); s.setAttribute("userId",id); s.setAttribute("name",name); s.setAttribute("role",role); s.setMaxInactiveInterval(30*60); }
}
