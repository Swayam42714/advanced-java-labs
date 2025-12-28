package u4_servlet;

import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;

public class TestServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.getWriter().println("Servlet working!");
    }
}
