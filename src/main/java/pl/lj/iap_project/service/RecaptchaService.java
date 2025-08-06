package pl.lj.iap_project.service;

public interface RecaptchaService {
    boolean verifyCaptcha(String responseToken);
}
