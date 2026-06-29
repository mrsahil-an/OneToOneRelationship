package in.belenits.service;

import in.belenits.dto.PersonRequest;
import in.belenits.dto.PersonResponse;

public interface PersonService {

    PersonResponse savePerson(PersonRequest personRequest);

    PersonResponse getPerson(Long id);
}
