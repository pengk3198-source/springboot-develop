package me.scpark.controller;

import org.springframework.ui.Model;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class ExampleController {
    @GetMapping("/thymeleaf/example")
    public String thymeleaf(Model model){
        Person person=new Person();
        person.setName("pk");
        person.setAge(21);
        person.setHobbies(Collections.singletonList(String.valueOf(List.of("sport", "ready", "game"))));
        //System.out.println(person.getName());
        model.addAttribute("student",person);
        return "example";

    }
    @GetMapping("/thymeleaf/test")
    public String test(Model model){
        model.addAttribute("name","pengkai");
        model.addAttribute("age",21);
        List<String> hobbies=new ArrayList<>();
        hobbies.add("sport");
        hobbies.add("read");
        hobbies.add("game");
        hobbies.add("movie");
        hobbies.add("eating");
        model.addAttribute("hobbies",hobbies);


        return  "test";

    }
    @GetMapping("/thymeleaf/test2")
    public String test2(Model model){
        Person person=new Person();
        person.setName("pk");
        person.setAge(22);
        List<String> hobbies=new ArrayList<>();
        hobbies.add("sport");
        hobbies.add("read");
        hobbies.add("game");
        hobbies.add("movie");
        hobbies.add("eating");
        person.setHobbies(hobbies);
        model.addAttribute("person",person);
        model.addAttribute("blogId",2);
        model.addAttribute("today", LocalDate.now());



        return "test2";
    }

    @Getter
    @Setter
    class Person{
        private  String name;
        private  int age;
        private List<String> hobbies;
    }
}
