package com.example.socialmediaapi.controllers;

import com.example.socialmediaapi.models.PersonV1;
import com.example.socialmediaapi.models.PersonV2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class versioningPersonController {

    @GetMapping("v1/person")
    public PersonV1 getFirstVersionOfPerson() {
        return new PersonV1("Bob");
    }

    @GetMapping("v2/person")
    public PersonV2 getSecondVersionOfPerson() {
        return new PersonV2("Bob", "Marale");
    }

    @GetMapping(path ="/person", params = "version=1")
    public PersonV1 getversion1usingRequesrparams() {
        return new PersonV1("Bob");
    }
    @GetMapping(path ="/person", params = "version=2")
    public PersonV2 getversion1usingRequesrparams2() {
        return new PersonV2("Bob", "Marale");
    }
}
