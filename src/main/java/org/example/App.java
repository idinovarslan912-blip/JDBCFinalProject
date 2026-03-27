package org.example;

import entity.Person;
import service.PersonService;
import service.serviceimpl.PersonServiceImpl;

public class App {

    public static void main( String[] args ){
        PersonService personService = new PersonServiceImpl();

        personService.createTablePersons();

        personService.insertPerson(new Person("Arslan",18,"Male","arslan@gmail.com"));

        System.out.println(personService.findPersonById(1L));


    }
}
