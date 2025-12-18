package de.tum.cit.fop;

import java.util.ArrayList;
import java.util.List;

public class PhoneBook {
    private List<Contact> contacts;

    public PhoneBook() {
        this.contacts = new ArrayList<>();
    }

    public String findContactNumber(String name){
       return contacts.stream().filter(s->s.getName().equals(name)).map(Contact::getPhoneNumber).findAny().orElse(null);
    }

    public void addNewContact(String name, String phonNumber, boolean isBayernPlayer){
        contacts.add(new Contact(name, phonNumber, isBayernPlayer));
    }

    public Contact removeContact(String name){
        Contact contact = contacts.stream().filter(s->s.getName().equals(name)).findAny().orElse(null);
        contacts.remove(contact);
        return contact;
    }

    public Contact updateContactNumber(String name, String newNumber){
       Contact updatedContact = contacts.stream().filter(s->s.getName().equals(name)).findFirst().orElse(null);
       if(updatedContact == null){
           return null;
       }
       updatedContact.setPhoneNumber(newNumber);
       contacts.replaceAll(s -> s.getName().equals(name) ? updatedContact : s);
       return updatedContact;
    }
    public List<Contact> findBayernPlayers(){
      return contacts.stream().filter(Contact::getIsBayernPlayer).toList();
    }
    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }
}
