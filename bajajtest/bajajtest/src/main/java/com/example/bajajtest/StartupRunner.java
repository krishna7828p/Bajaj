package com.example.bajajtest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class StartupRunner implements ApplicationRunner {

//    @Value("${app.name}")
//    private String name;
//
//    @Value("${app.regNo}")
//    private String regNo;
//
//    @Value("${app.email}")
//    private String email;
//
//    @Value("${webhook.init.url}")
//    private String initUrl;
//
//    @Value("${webhook.submit.url}")
//    private String defaultSubmitUrl;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        // Step 1: Generate Webhook
        RegistrationRequest request = new RegistrationRequest("John Doe", "REG12347", "john@example.com");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RegistrationRequest> entity = new HttpEntity<>(request, headers);
        ResponseEntity<WebhookResponse> response = restTemplate.exchange("https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA", HttpMethod.POST, entity, WebhookResponse.class);

        String accessToken = null;
        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            String webhookUrl = response.getBody().getWebhook();
            accessToken = response.getBody().getAccessToken();

            System.out.println("Webhook URL: " + webhookUrl);
            System.out.println("Access Token: " + accessToken);
        }
        // Step 2: Determine which SQL to use
//            int lastDigit = Integer.parseInt(regNo.replaceAll("\\D", ""));
//
//            String finalQuery = (lastDigit % 2 == 0)
//                    ? solveQuestion2()
//                    : solveQuestion1();
//
//            // Step 3: Submit the final SQL query
        headers.setBearerAuth(accessToken);
        String finalQuery;
        SubmissionRequest submission = new SubmissionRequest("SELECT \n" +
                "    p.AMOUNT AS SALARY,\n" +
                "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\n" +
                "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\n" +
                "    d.DEPARTMENT_NAME\n" +
                "FROM PAYMENTS p\n" +
                "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID\n" +
                "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\n" +
                "WHERE DAY(p.PAYMENT_TIME) <> 1\n" +
                "ORDER BY p.AMOUNT DESC\n" +
                "LIMIT 1;\n");
        // Step 1: Build headers
        HttpHeaders head = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken); // this sets "Authorization: Bearer <accessToken>"

// Step 2: Wrap submission + headers into HttpEntity
//        SubmissionRequest submissions = new SubmissionRequest(finalQuery);
        HttpEntity<SubmissionRequest> submissionEntity = new HttpEntity<>(submission, headers);

// Step 3: Submit final SQL query
        ResponseEntity<String> submitResponse =
                restTemplate.exchange("https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA", HttpMethod.POST, submissionEntity, String.class);

        System.out.println("Submission Response: " + submitResponse.getBody());




        System.out.println("Submission Response: " + submitResponse.getBody());
    }
    }

//    private String solveQuestion1() {
//        // Replace with the actual SQL from Question 1
//        return "SELECT * FROM table WHERE condition_for_question_1;";
//    }
//
//    private String solveQuestion2() {
//        // Replace with the actual SQL from Question 2
//        return "SELECT * FROM table WHERE condition_for_question_2;";
//            }
        //}


