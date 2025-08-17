package pl.lj.iap_project.service;

import jakarta.servlet.http.HttpServletResponse;
import pl.lj.iap_project.entity.Reservation;

import java.io.IOException;

public interface InvoiceService {
    void generateInvoice(Reservation reservation, HttpServletResponse response) throws IOException;
}
