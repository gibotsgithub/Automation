package StepDefinition;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

import javax.mail.*;
import javax.mail.internet.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;
import java.util.zip.*;

public class GenerateReport {

    public static void main(String[] args) {
        File reportOutputDirectory = new File("target");
        List<String> jsonFiles = new ArrayList<>();
        jsonFiles.add("target/cucumber-reports/Cucumber.json");

        Configuration configuration = new Configuration(reportOutputDirectory, "my-cucumber-project");

        // Optional configuration - Add additional metadata, if needed
        configuration.addClassifications("Platform", "Windows");
        configuration.addClassifications("Browser", "Chrome");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, configuration);
        try {
            reportBuilder.generateReports();
            System.out.println("Report generated successfully.");
            //sendReportEmail();
        } catch (Exception e) {
            System.err.println("Something went wrong with generating the report.");
            e.printStackTrace();
        }
    }

//    private static void sendReportEmail() {
//        // Email properties
//        String host = "smtp.gmail.com";  // Replace with your SMTP server
//        String port = "587";  // Replace with your SMTP port
//        final String username = "atul.b@aiqod.com";  // Replace with your email
//        final String password = "Atul.b@123";  // Replace with your email password
//
//        // Recipient's email
//        String toAddress = "surbhi.r@aiqod.com";  // Replace with recipient's email
//
//        // Email subject and message
//        String subject = "Test Report";
//        String message = "Please find the test report attached.";
//
//        // Directory to be zipped
//        String sourceDirectory = "target/cucumber-html-reports";
//        // Path to the ZIP file
//        String zipFilePath = "target/cucumber-html-reports.zip";
//
//        try {
//            zipDirectory(sourceDirectory, zipFilePath);
//            Properties properties = new Properties();
//            properties.put("mail.smtp.host", host);
//            properties.put("mail.smtp.port", port);
//            properties.put("mail.smtp.auth", "true");
//            properties.put("mail.smtp.starttls.enable", "true");
//
//            // Create a new session with an authenticator
//            Authenticator auth = new Authenticator() {
//                public PasswordAuthentication getPasswordAuthentication() {
//                    return new PasswordAuthentication(username, password);
//                }
//            };
//
//            Session session = Session.getInstance(properties, auth);
//
//            // Create a new email message
//            Message msg = new MimeMessage(session);
//            msg.setFrom(new InternetAddress(username));
//            InternetAddress[] toAddresses = { new InternetAddress(toAddress) };
//            msg.setRecipients(Message.RecipientType.TO, toAddresses);
//            msg.setSubject(subject);
//            msg.setSentDate(new java.util.Date());
//
//            // Create message part
//            MimeBodyPart messageBodyPart = new MimeBodyPart();
//            messageBodyPart.setContent(message, "text/html");
//
//            // Create multipart
//            Multipart multipart = new MimeMultipart();
//            multipart.addBodyPart(messageBodyPart);
//
//            // Add attachment
//            MimeBodyPart attachPart = new MimeBodyPart();
//            attachPart.attachFile(new File(zipFilePath));
//            multipart.addBodyPart(attachPart);
//
//            // Set the multipart as email content
//            msg.setContent(multipart);
//
//            // Send the email
//            Transport.send(msg);
//            System.out.println("Email sent successfully.");
//        } catch (MessagingException | IOException e) {
//            System.err.println("Could not send email.");
//            e.printStackTrace();
//        }
//    }

    private static void zipDirectory(String sourceDirPath, String zipFilePath) throws IOException {
        Path zipFile = Files.createFile(Paths.get(zipFilePath));
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(Files.newOutputStream(zipFile));
             Stream<Path> paths = Files.walk(Paths.get(sourceDirPath))) {
            paths.filter(path -> !Files.isDirectory(path))
                 .forEach(path -> {
                     ZipEntry zipEntry = new ZipEntry(Paths.get(sourceDirPath).relativize(path).toString());
                     try {
                         zipOutputStream.putNextEntry(zipEntry);
                         Files.copy(path, zipOutputStream);
                         zipOutputStream.closeEntry();
                     } catch (IOException e) {
                         System.err.println("Could not zip file: " + path);
                         e.printStackTrace();
                     }
                 });
        }
    }
}
