package org.xuaxpedia.hubspot.business;

import org.springframework.stereotype.Service;
import org.xuaxpedia.hubspot.client.HubspotClient;
import org.xuaxpedia.hubspot.entity.Contact;
import org.xuaxpedia.hubspot.entity.ContactResult;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ContactServiceImpl implements ContactService {

    HubspotClient hubspotClient;

    ContactServiceImpl(HubspotClient hubspotClient) {
        this.hubspotClient = hubspotClient;
    }

    @Override
    public Flux<Contact> getContacts() {
        return hubspotClient.getContacts().flatMapIterable(ContactResult::getResults);
    }

    @Override
    public Mono<Contact> getContactById(String contactId) {
        return hubspotClient.getContactById(contactId);
    }

    @Override
    public Mono<Void> createContact(Contact contact) {
        return hubspotClient.postContact(contact);
    }

    @Override
    public Mono<Void> patchContact(String contactId, Contact contact) {
        return hubspotClient.patchContact(contactId, contact);
    }

}
