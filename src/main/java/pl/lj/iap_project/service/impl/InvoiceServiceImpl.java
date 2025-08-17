package pl.lj.iap_project.service.impl;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import pl.lj.iap_project.entity.AppUser;
import pl.lj.iap_project.entity.Reservation;
import pl.lj.iap_project.entity.Vehicle;
import pl.lj.iap_project.service.InvoiceService;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class InvoiceServiceImpl implements InvoiceService {


    @Override
    public void generateInvoice(Reservation reservation, HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=faktura_" + reservation.getId() + ".pdf");

        PdfWriter writer = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        //  Wczytywanie czcionki Arial z pliku
        byte[] fontBytes = Files.readAllBytes(Paths.get("src/main/resources/fonts/Arial.ttf"));
        PdfFont font = PdfFontFactory.createFont(fontBytes, PdfEncodings.IDENTITY_H, PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);

        document.setFont(font);

        AppUser user = reservation.getCustomer();
        Vehicle vehicle = reservation.getVehicle();

        document.add(new Paragraph("Faktura za rezerwację pojazdu")
                .setBold()
                .setFontSize(14));

        document.add(new Paragraph("\nDane klienta:").setBold());
        document.add(new Paragraph("Imię: " + user.getFirstName()));
        document.add(new Paragraph("Nazwisko: " + user.getLastName()));
        document.add(new Paragraph("Email: " + user.getEmail()));
        document.add(new Paragraph("Konto aktywne: " + (user.isEnabled() ? "Tak" : "Nie")));

        document.add(new Paragraph("\nDane pojazdu:").setBold());
        document.add(new Paragraph("Model: " + vehicle.getModel()));
        document.add(new Paragraph("Rok produkcji: " + vehicle.getYear()));
        document.add(new Paragraph("Moc: " + vehicle.getHorsepower() + " KM"));

        document.add(new Paragraph("\nData utworzenia rezerwacji: " + reservation.getCreatedAt()));

        document.close();
    }
}