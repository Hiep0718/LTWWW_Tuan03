package iuh.fit.se.servlet;

import iuh.fit.se.model.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet( name = "registration-form",value = "/Page/registration-form")
public class RegistrationForm extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegistrationForm() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // TODO: Auto-generated method stub
        response.getWriter().append("Served at: ").append(request.getContextPath());

        // Get data from form
        String fname = request.getParameter("firstname");    // Đổi từ "txtFName" thành "firstname"
        String lname = request.getParameter("lastname");     // Đổi từ "txtLName" thành "lastname"
        String day = request.getParameter("day");
        String month = request.getParameter("month");
        String year = request.getParameter("year");
        String email = request.getParameter("email");        // Đổi từ "txtEmail" thành "email"
        String mobileNumber = request.getParameter("mobile"); // Đổi từ "txtMobileNumber" thành "mobile"
        String gender = request.getParameter("gender");      // Đổi từ "rdGender" thành "gender"
        String address = request.getParameter("address");    // Đổi từ "txtAddress" thành "address"
        String city = request.getParameter("city");          // Đổi từ "txtCity" thành "city"
        String pincode = request.getParameter("pincode");    // Đổi từ "txtPinCode" thành "pincode"
        String state = request.getParameter("state");        // Đổi từ "txtState" thành "state"
        String country = request.getParameter("country");    // Đổi từ "txtCountry" thành "country"
        String hobbies = request.getParameter("hobbies");    // Đổi từ "chkHobbies" thành "hobbies"
        String course = request.getParameter("course");      // Đổi từ "txtCourse" thành "course"

        String birthdate = day + "/" + month + "/" + year;
        // Set data to Student
        Student sv = new Student();
        sv.setFirstName(fname);
        sv.setLastName(lname);
        sv.setEmail(email);
        sv.setGender(gender);
        sv.setDateOfBirth(birthdate);

        // Set object student to request object
        request.setAttribute("student", sv);

        // Forward to result-form.jsp
        RequestDispatcher rd = request.getRequestDispatcher("result-form.jsp");
        rd.forward(request, response);
    }
}
