package edu.wgu.d387_sample_code.rest;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newFixedThreadPool;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class welcome {



    private String englishMessage;
    private String frenchMessage;
    private String combinedMessage;
    static ExecutorService messageExecutor = newFixedThreadPool(5);

    @PostConstruct
    public void welcomeMessages() {
        Properties properties = new Properties();
        messageExecutor.execute(()-> {
            try {
                InputStream stream = new ClassPathResource("welcome_en_US.properties").getInputStream();
                properties.load(stream);
                englishMessage = properties.getProperty("welcome");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        messageExecutor.execute(()-> {
            try {
                InputStream stream = new ClassPathResource("welcome_fr_CA.properties").getInputStream();
                properties.load(stream);
                frenchMessage = properties.getProperty("welcome");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @RequestMapping(path = "/welcome", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public String[] getWelcomeMessage() {
        String finalMessage = englishMessage + " " + frenchMessage;
        return new String[]{finalMessage};
    }











// THIS WAY DID NOT ACCOMPLISH THE MULTITHREAD GOAL OF THE ASSIGNMENT
//
//    private String englishWelcome;
//    private String frenchWelcome;
//
//    @PostConstruct
//    public void welcomeMessages() {
//        try {
//            Properties properties = new Properties();
//            InputStream stream1 = new ClassPathResource("welcome_en_US.properties").getInputStream();
//            properties.load(stream1);
//            englishWelcome = properties.getProperty("welcome");
//            InputStream stream2 = new ClassPathResource("welcome_fr_CA.properties").getInputStream();
//            properties.load(stream2);
//            frenchWelcome = properties.getProperty("welcome");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    @GetMapping("/welcome")
//    public String getEnglishWelcome() {
//        return englishWelcome + " " + frenchWelcome;
//    }
}
