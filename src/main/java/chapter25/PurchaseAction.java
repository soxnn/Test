package chapter25;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class PurchaseAction extends Action{
	@SuppressWarnings("unchecked")
	public String execute(
		HttpServletRequest request,HttpServletResponse response
	) throws Exception{
		
		HttpSession session=request.getSession();
		
		String name=request.getParameter("name");
		String address=request.getParameter("address");
		if (name.isEmpty() || address.isEmpty()) {
			return "purchase-error-empty.jsp";
		}
		
		session.removeAttribute("cart");
		return "purchase-out.jsp";
	}
}
