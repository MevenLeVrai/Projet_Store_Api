package tp.example.store.jpa;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    private PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/persons")
    public List<Person> getAllPersons() {
        // Select all BBD
        List<Person> persons = personRepository.findAll();
        return persons;
    }

    @GetMapping("/persons/{id}")
    public Person getPersonsById(@PathVariable("id")Long id) {
        // Select Person by id
        Person person = personRepository.findById(id).orElseGet(null);
        return person;
    }

    @PostMapping("/save-person")
    public Person newPerson(@RequestBody Person person){
        return personRepository.save(person);
    }

    @PostMapping("/save-person/{id}")
    public Person savePerson(@PathVariable Long id, @RequestBody Person person) {

        // Modifier l'article en fonction de l'ID
        if(personRepository.findById(id).isPresent()){
            person.setId(id);
            return personRepository.save(person);
        }

        // Comme @GeneratedValue(strategy = GenerationType.IDENTITY) dans l'id de Person
        // On recreer un id par défaut
        else {
            return personRepository.save(person);
        }
    }

    @DeleteMapping("/delete/{id}")
    public boolean deletePersonsById(@PathVariable("id")Long id){
        // Verifie l'existence de l'id - le supprime - renvoie true
        if(personRepository.findById(id).isPresent()) {
            // Delete Person by id
            personRepository.deleteById(id);
            return true;
        }
        // L'id n'existe pas - renvoie false
        return false;
    }
}