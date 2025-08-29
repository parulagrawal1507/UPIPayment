package org.example.model;

import org.example.enums.ServerStatus;

import java.util.Objects;

public class Bank {
    private String name;
    private ServerStatus status;

    public Bank(String name) {
        this.name = name;
        this.status = ServerStatus.UP;
    }

    public String getName() {
        return name;
    }

    public ServerStatus getStatus() {
        return status;
    }

    public void setStatus(ServerStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Bank bank = (Bank) obj;
        return Objects.equals(name, bank.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Bank{" +
                "name='" + name + '\'' +
                ", status=" + status +
                '}';
    }
}
