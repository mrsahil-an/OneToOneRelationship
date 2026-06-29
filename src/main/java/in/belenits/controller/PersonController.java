package in.belenits.controller;

import in.belenits.dto.PersonRequest;
import in.belenits.dto.PersonResponse;
import in.belenits.response.ApiResponse;
import in.belenits.service.PersonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PersonResponse>> savePerson(
            @RequestBody PersonRequest request) {

        PersonResponse response = personService.savePerson(request);

        ApiResponse<PersonResponse> apiResponse = new ApiResponse<>(
                HttpStatus.CREATED.value(),
                "Person created successfully",
                response
        );

        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonResponse>> getPerson(
            @PathVariable Long id) {

        PersonResponse response = personService.getPerson(id);

        ApiResponse<PersonResponse> apiResponse = new ApiResponse<>(
                HttpStatus.OK.value(),
                "Person fetched successfully",
                response
        );

        return ResponseEntity.ok(apiResponse);
    }
}
