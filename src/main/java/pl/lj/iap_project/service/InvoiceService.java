package pl.lj.iap_project.service;

import jakarta.servlet.http.HttpServletResponse;
import pl.lj.iap_project.entity.Reservation;

import java.io.IOException;
import java.util.Locale;

public interface InvoiceService {
    void generateInvoice(Reservation reservation, HttpServletResponse response, Locale locale) throws IOException;
}
