package org.xuaxpedia.hubspot.expose;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.xuaxpedia.hubspot.business.ContactService;
import org.xuaxpedia.hubspot.entity.Contact;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/hubspot")
public class HubspotController {

    ContactService contactService;

    HubspotController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contacts")
    public Flux<Contact> getContacts() {
        return contactService.getContacts();
    }
    
    @GetMapping("/contacts/{id}")
    public Mono<Contact> getContactById(@PathVariable String contactId) {
        return contactService.getContactById(contactId);
    }

    @PostMapping("/contacts")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Void> createContact(@RequestBody Contact contact) {
        return contactService.createContact(contact);
    }

    @PatchMapping("/contacts/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<Void> patchMethodName(@PathVariable String id, @RequestBody Contact contact) {       
        return contactService.patchContact(id, contact);
    }    

}