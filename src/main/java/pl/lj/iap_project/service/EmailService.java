package pl.lj.iap_project.service;

public interface EmailService {
    void send(String to, String subject, String content);
}