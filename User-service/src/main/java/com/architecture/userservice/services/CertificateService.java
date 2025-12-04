package com.architecture.userservice.services;

import com.architecture.userservice.entities.Etudiant;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class CertificateService {

    /**
     * Génère un certificat PDF pour un étudiant
     * 
     * @param etudiant   L'étudiant pour lequel générer le certificat
     * @param coursTitle Le titre du cours
     * @param note       La note obtenue
     * @return Le PDF sous forme de tableau d'octets
     */
    public byte[] generateCertificate(Etudiant etudiant, String coursTitle, Double note) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Titre du certificat
            Paragraph title = new Paragraph("CERTIFICAT DE RÉUSSITE")
                    .setFontSize(24)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(ColorConstants.BLUE);
            document.add(title);

            // Espacement
            document.add(new Paragraph("\n"));

            // Texte principal
            Paragraph mainText = new Paragraph("Ce certificat atteste que")
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.CENTER);
            document.add(mainText);

            // Nom de l'étudiant
            Paragraph studentName = new Paragraph(etudiant.getFirstName() + " " + etudiant.getLastName())
                    .setFontSize(20)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(ColorConstants.DARK_GRAY);
            document.add(studentName);

            // Texte du cours
            Paragraph courseText = new Paragraph("a réussi avec succès le cours")
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.CENTER);
            document.add(courseText);

            // Titre du cours
            Paragraph courseTitle = new Paragraph(coursTitle)
                    .setFontSize(18)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(ColorConstants.BLUE);
            document.add(courseTitle);

            // Note
            if (note != null) {
                Paragraph gradeText = new Paragraph("avec une note de " + String.format("%.2f", note) + "/20")
                        .setFontSize(14)
                        .setTextAlignment(TextAlignment.CENTER);
                document.add(gradeText);
            }

            // Espacement
            document.add(new Paragraph("\n\n"));

            // Date
            String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            Paragraph dateText = new Paragraph("Délivré le " + currentDate)
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setItalic();
            document.add(dateText);

            // Signature
            document.add(new Paragraph("\n\n"));
            Paragraph signature = new Paragraph("E-Learning Platform")
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold();
            document.add(signature);

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du certificat: " + e.getMessage(), e);
        }
    }
}
