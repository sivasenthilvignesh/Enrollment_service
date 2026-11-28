package com.seacode.enrollment.service;

import com.seacode.enrollment.entity.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentEmailService {

    @Autowired private JavaMailSender mailSender;

    @Value("${app.notification.email}")
    private String companyEmail;

    /** Notify company about new enrollment with student details */
    public void notifyCompany(Enrollment e) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(companyEmail);
            msg.setReplyTo(e.getEmail());
            msg.setSubject("New Enrollment: " + e.getName() + " (" + e.getCourse() + ")");
            msg.setText(
                    "New student enrollment received:\n\n" +
                            "───────────────────────────\n" +
                            "👤 Name           : " + e.getName() + "\n" +
                            "📧 Email          : " + e.getEmail() + "\n" +
                            "📞 Phone          : " + e.getPhone() + "\n" +
                            "🎓 Degree         : " + e.getDegree() + "\n" +
                            "📅 Year of Passout: " + e.getYearOfPassout() + "\n" +
                            "📚 Course         : " + e.getCourse() + "\n" +
                            "───────────────────────────\n\n" +
                            "ACTION REQUIRED: Schedule demo and reply to student at " + e.getEmail()
            );
            mailSender.send(msg);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /** Send confirmation to student */
    public void notifyStudent(Enrollment e) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(e.getEmail());
            msg.setSubject("🎉 Welcome to SEACODE TECHNOLOGIES - Enrollment Confirmed");
            msg.setText(
                    "Dear " + e.getName() + ",\n\n" +
                            "Thank you for enrolling in '" + e.getCourse() + "'!\n\n" +
                            "Your free demo class details will be shared shortly.\n\n" +
                            "Enrollment Summary:\n" +
                            "Course: " + e.getCourse() + "\n" +
                            "Phone: " + e.getPhone() + "\n" +
                            "Degree: " + e.getDegree() + "\n" +
                            "Year of Passout: " + e.getYearOfPassout() + "\n\n" +
                            "Our team will contact you soon.\n\n" +
                            "Regards,\nSEACODE TECHNOLOGIES\nDive Deep. Build Smart."
            );
            mailSender.send(msg);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}