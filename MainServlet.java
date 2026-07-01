package com.wipro.payroll.servlets;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.wipro.payroll.bean.*;
import com.wipro.payroll.service.*;
import com.wipro.payroll.util.*;
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Administrator administrator = new Administrator();

    public String generatePayslip(HttpServletRequest request) {
        String empId = request.getParameter("empId");
        String month = request.getParameter("month");
        String year = request.getParameter("year");
        String basicStr = request.getParameter("basic");
        String commutationStr = request.getParameter("commutation");
        String hrAllowanceStr = request.getParameter("hrAllowance");

        PayslipBean payslipBean = new PayslipBean();
        payslipBean.setEmpId(empId);
        payslipBean.setMonth(month);
        payslipBean.setYear(year);

        try {
            payslipBean.setBasic(basicStr != null ? Double.parseDouble(basicStr) : 0);
            payslipBean.setCommutation(commutationStr != null ? Double.parseDouble(commutationStr) : 0);
            payslipBean.setHrAllowance(hrAllowanceStr != null ? Double.parseDouble(hrAllowanceStr) : 0);
        } catch (NumberFormatException e) {
            return "INVALID INPUT";
        }

        try {
            return administrator.addPayslip(payslipBean);
        } catch (InvalidInputException e) {
            return e.toString();
        }
    }

    public PayslipBean viewPayslip(HttpServletRequest request) {
        String empId = request.getParameter("empId");
        String month = request.getParameter("month");
        String year = request.getParameter("year");
        return administrator.viewPayslip(empId, month, year);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if ("generate".equals(operation)) {
            String result = generatePayslip(request);
            if ("FAIL".equals(result) || "INVALID INPUT".equals(result)
                    || "INVALID MONTH OR YEAR".equals(result) || "ALREADY EXISTS".equals(result)) {
                response.sendRedirect("error.html");
            } else {
                response.sendRedirect("success.html");
            }
        } else if ("view".equals(operation)) {
            PayslipBean payslipBean = viewPayslip(request);
            if (payslipBean == null) {
                request.setAttribute("message", "No matching records exists! Please try again!");
            } else {
                request.setAttribute("payslip", payslipBean);
            }
            request.getRequestDispatcher("displayPayslip.jsp").forward(request, response);
        }
    }
}