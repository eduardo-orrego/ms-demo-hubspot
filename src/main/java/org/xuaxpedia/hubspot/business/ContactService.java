package org.xuaxpedia.hubspot.business;

import org.xuaxpedia.hubspot.entity.Contact;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ContactService {

    Flux<Contact> getContacts();
    Mono<Contact> getContactById(String contactId);
    Mono<Void> createContact(Contact contact);
    Mono<Void> patchContact(String contactId, Contact contact);

}
