package in.belenits.service.impl;

import in.belenits.dto.PersonRequest;
import in.belenits.dto.PersonResponse;
import in.belenits.model.Passport;
import in.belenits.model.Person;
import in.belenits.repository.PersonRepository;
import in.belenits.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public PersonResponse savePerson(PersonRequest request) {

        Passport passport = new Passport();
        passport.setPassportNumber(request.getPassportNumber());
        passport.setIssueDate(request.getIssueDate());
        passport.setExpiryDate(request.getExpiryDate());

        Person person = new Person();
        person.setName(request.getName());
        person.setGender(request.getGender());
        person.setPhoneNumber(request.getPhoneNumber());

        person.setPassport(passport);
        passport.setPerson(person);

        Person savedPerson = personRepository.save(person);

        PersonResponse response = new PersonResponse();
        response.setId(savedPerson.getId());
        response.setName(savedPerson.getName());
        response.setGender(savedPerson.getGender());
        response.setPhoneNumber(savedPerson.getPhoneNumber());
        response.setPassportNumber(savedPerson.getPassport().getPassportNumber());
        response.setIssueDate(savedPerson.getPassport().getIssueDate());
        response.setExpiryDate(savedPerson.getPassport().getExpiryDate());

        return response;
    }

    @Override
    public PersonResponse getPerson(Long id) {

        Person person = personRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with this id"));

        PersonResponse personResponse = new PersonResponse();
        personResponse.setId(person.getId());
        personResponse.setName(person.getName());
        personResponse.setGender(person.getGender());
        personResponse.setPhoneNumber(person.getPhoneNumber());

        if (person.getPassport() != null) {
            personResponse.setPassportNumber(person.getPassport().getPassportNumber());
            personResponse.setIssueDate(person.getPassport().getIssueDate());
            personResponse.setExpiryDate(person.getPassport().getExpiryDate());
        }

        return personResponse;
    }
}
