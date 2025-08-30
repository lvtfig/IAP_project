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
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import java.util.ResourceBundle;

@Service
public class InvoiceServiceImpl implements InvoiceService {


    @Override
    public void generateInvoice(Reservation reservation, HttpServletResponse response, Locale locale) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=faktura_" + reservation.getId() + ".pdf");

        PdfWriter writer = new PdfWriter(response.getOutputStream());
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        // Czcionka
        byte[] fontBytes = Files.readAllBytes(Paths.get("src/main/resources/fonts/Arial.ttf"));
        PdfFont font = PdfFontFactory.createFont(fontBytes, PdfEncodings.IDENTITY_H, PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
        document.setFont(font);

        // Wczytaj tłumaczenia
        ResourceBundle bundle = ResourceBundle.getBundle("i18n.messages", locale);

        AppUser user = reservation.getCustomer();
        Vehicle vehicle = reservation.getVehicle();

        document.add(new Paragraph(bundle.getString("invoice.title")).setBold().setFontSize(14));

        document.add(new Paragraph("\n" + bundle.getString("invoice.customerData")).setBold());
        document.add(new Paragraph(bundle.getString("invoice.firstName") + ": " + user.getFirstName()));
        document.add(new Paragraph(bundle.getString("invoice.lastName") + ": " + user.getLastName()));
        document.add(new Paragraph(bundle.getString("invoice.email") + ": " + user.getEmail()));
        document.add(new Paragraph(bundle.getString("invoice.enabled") + ": " +
                (user.isEnabled() ? bundle.getString("invoice.yes") : bundle.getString("invoice.no"))));

        document.add(new Paragraph("\n" + bundle.getString("invoice.vehicleData")).setBold());
        document.add(new Paragraph(bundle.getString("invoice.model") + ": " + vehicle.getModel()));
        document.add(new Paragraph(bundle.getString("invoice.year") + ": " + vehicle.getYear()));
        document.add(new Paragraph(bundle.getString("invoice.horsepower") + ": " + vehicle.getHorsepower() + " KM"));

        DateTimeFormatter formatter = DateTimeFormatter
                .ofLocalizedDateTime(FormatStyle.LONG, FormatStyle.SHORT)
                .withLocale(locale);

        String formattedDate = reservation.getCreatedAt().format(formatter);

        document.add(new Paragraph("\n" + bundle.getString("invoice.createdAt") + ": " + formattedDate));

        document.close();
    }
}