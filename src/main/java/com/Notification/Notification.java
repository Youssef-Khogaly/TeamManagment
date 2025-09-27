package com.Notification;


import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Notification implements Comparable<Notification> {
    private String id;
    private String message;
    private Set<String> recipientIDs;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String[] getRecipientIDs() {
        return recipientIDs.toArray(String[]::new);
    }

    public void setRecipientIDs(List<String> recipientIDs) {
        this.recipientIDs =  new TreeSet<>(recipientIDs);
    }
    public void addRecipientID(String recipientID){
        this.recipientIDs.add(recipientID);
    }
    public void removeRecipientID(String recipientID){
        this.recipientIDs.remove(recipientID);
    }
    public boolean isRecipient(String recipientID){
        return this.recipientIDs.contains(recipientID);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Notification that = (Notification) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public int compareTo(Notification o) {
        return this.getId().compareTo(o.getId());
    }
}

