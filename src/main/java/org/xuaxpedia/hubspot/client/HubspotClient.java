package org.xuaxpedia.hubspot.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.xuaxpedia.hubspot.entity.Contact;
import org.xuaxpedia.hubspot.entity.ContactResult;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class HubspotClient {
    public HubspotClient() {
    }

    @Value("${hubspot.toctoc}")
    private String toctoc;

    public Flux<ContactResult> getContacts() {
        WebClient webClient = WebClient.create("https://api.hubapi.com/crm/v3/objects/contacts");
        return webClient.get()
        .header("Authorization", "Bearer " + toctoc)
        .retrieve()
        .bodyToFlux(ContactResult.class);
    }

    public Mono<Contact> getContactById(String contactId) {
        WebClient webClient = WebClient.create("https://api.hubapi.com/crm/v3/objects/contacts/".concat(contactId));
        return webClient.get()
        .header("Authorization", "Bearer " + toctoc)
        .retrieve()
        .bodyToMono(Contact.class);
    }

    public Mono<Void> postContact(Contact contact) {
        WebClient webClient = WebClient.create("https://api.hubapi.com/crm/v3/objects/contacts");
        return webClient.post().bodyValue(contact).header("Authorization", "Bearer " + toctoc).retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<Void> patchContact(String contactId, Contact contact) {
        WebClient webClient = WebClient.create("https://api.hubapi.com/crm/v3/objects/contacts/" + contactId);
        return webClient.patch().bodyValue(contact).header("Authorization", "Bearer " + toctoc).retrieve()
                .bodyToMono(Void.class);
    }

}
