package com.wipro.payroll.dao;

import com.wipro.payroll.bean.*;
import com.wipro.payroll.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PayslipDAO {

    public String createPayslip(PayslipBean payslipBean) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(payslipBean);
            transaction.commit();
            return "SUCCESS";
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return "FAIL";
        }
    }

    public PayslipBean fetchPayslip(String empID, String month, String year) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        	PayslipId id = new PayslipId(empID, month, year);
            return session.get(PayslipBean.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean payslipExists(String empID, String month, String year) {
        PayslipBean payslipBean = fetchPayslip(empID, month, year);
        return payslipBean != null;
    }
}