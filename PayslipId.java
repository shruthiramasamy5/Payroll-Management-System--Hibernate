package com.wipro.payroll.bean;
import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class PayslipId implements Serializable {
	private static final long serialVersionUID = 1L;

	@Column(name = "EMPID")
    private String empId;

    @Column(name = "MONTH")
    private String month;

    @Column(name = "YEAR")
    private String year;

    public PayslipId() {}

    public PayslipId(String empId, String month, String year) {
        this.empId = empId;
        this.month = month;
        this.year = year;
    }

    public String getEmpId() {
        return empId;
    }
    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getMonth() {
        return month;
    }
    public void setMonth(String month) {
        this.month = month;
    }

    public String getYear() {
        return year;
    }
    public void setYear(String year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PayslipId that = (PayslipId) o;
        return Objects.equals(empId, that.empId)
                && Objects.equals(month, that.month)
                && Objects.equals(year, that.year);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empId, month, year);
    }
}