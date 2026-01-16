package org.example.collectioncodes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;


public class Dinesh {
    private List<String> friends;
    private Map<String,Integer> firendContact;

    public List<String> getFriends() {
        return friends;
    }

    public void setFriends(List<String> friends) {
        this.friends = friends;
    }

    public Map<String, Integer> getFirendContact() {
        return firendContact;
    }

    public void setFirendContact(Map<String, Integer> firendContact) {
        this.firendContact = firendContact;
    }

    @Override
    public String toString() {
        return "Dinesh{" +
                "friends=" + friends +
                ", firendContach=" + firendContact +
                '}';
    }
}
