package edu.wgu.d387_sample_code.rest;


import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PostConstruct;

@RestController
@CrossOrigin
@RequestMapping("/api")

public class timeZone {

    private Integer UTC;
    private Integer ET;
    private Integer MT;
    private String converUTC;
    private String converET;
    private String converMT;

    @PostConstruct
    public void convertTimeZone() {
        this.ET = 9;
        this.UTC = ET + 5;
        this.MT = ET - 2;
        this.converUTC = this.UTC + ":00";
        this.converET = this.ET + ":00";
        this.converMT = this.MT + ":00";
    }

    @RequestMapping(path = "/timezone", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public String[] getTimeZone() {
        return new String[] { this.converUTC, this.converET, this.converMT };
    }



}
