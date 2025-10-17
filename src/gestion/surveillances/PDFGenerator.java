package gestion.surveillances;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.List;

public class PDFGenerator {


    public static void generatePDF(String fileName, List<String[]> data, String profeseur, List<Surveillance> surveillances) {
        String downloadsPath = getDownloadsPath();

        String dest = Paths.get(downloadsPath, fileName).toString();

        try {
            PdfWriter writer = new PdfWriter(dest);

            PdfDocument pdfDoc = new PdfDocument(writer);

            Document document = new Document(pdfDoc);

            Paragraph title = new Paragraph("UNIVERSITE ABDELMALEK ESSAADI FACULTE DES SCIENCES TETOUAN")
                    .setFontSize(14)
                    .setBold()
                    .setTextAlignment(TextAlignment.LEFT)
                    .setFontColor(ColorConstants.BLUE).setMarginBottom(15);
            document.add(title);

            Paragraph subtitle = new Paragraph("Madame, Monsieur le Professeur: " + profeseur)
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.LEFT)
                    .setFontColor(ColorConstants.BLACK);
            document.add(subtitle);

            Paragraph subtitle2 = new Paragraph("J’ai l’honneur de vous demander de bien vouloir assurer les surveillances ci‐dessous.")
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.LEFT)
                    .setFontColor(ColorConstants.BLACK).setMarginBottom(10);
            document.add(subtitle2);

            Table table = new Table(UnitValue.createPercentArray(data.get(0).length)).useAllAvailableWidth();

            String[] headers = {"Examen", "Filière", "Date", "Durée", "Local"};

            for (String header : headers) {
                table.addHeaderCell(new Paragraph(header)
                        .setFontSize(10)
                        .setBold()
                        .setTextAlignment(TextAlignment.CENTER)
                        .setFontColor(ColorConstants.BLACK)); 
            }

            for (String[] row : data) {
                for (String cell : row) {
                    table.addCell(new Paragraph(cell)
                            .setFontSize(10)
                            .setTextAlignment(TextAlignment.CENTER));
                }
            }

            document.add(table);

            int totalRows = data.size(); 
            Paragraph totalParagraph = new Paragraph("Total des surveillances: " + totalRows)
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.LEFT)
                    .setFontColor(ColorConstants.BLACK).setMarginTop(10);
            document.add(totalParagraph);

            Paragraph subtitle3 = new Paragraph("Fait à Tétouan le, mercredi 8 janvier 2025")
                    .setFontSize(10)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(ColorConstants.BLACK);
            document.add(subtitle3);

            Paragraph subtitle4 = new Paragraph("Le Doyen")
                    .setFontSize(10)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontColor(ColorConstants.BLACK);
            document.add(subtitle4);

            Paragraph note = new Paragraph("Note sur l’organisation des contrôles\n" +
                    "1.- Etre présent 15 minutos antes l’heure prévue pour le début de l’épreuve.\n" +
                    "2.- Installer les étudiants dans à leur place portant le numéro de contrôle, de déposer tous leurs documents à la place indiquée et de mettre en évidence sur la table leur carte d’étudiants avant la distribution des sujets de contrôles.")
                    .setFontSize(10)
                    .setTextAlignment(TextAlignment.LEFT)
                    .setFontColor(ColorConstants.BLACK);
            document.add(note);

            document.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error creating PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }


    private static String getDownloadsPath() {
        String userHome = System.getProperty("user.home");

        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            // Windows
            return Paths.get(userHome, "Downloads").toString();
        } else if (os.contains("mac")) {
            // macOS
            return Paths.get(userHome, "Downloads").toString();
        } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
            // Linux/Unix
            return Paths.get(userHome, "Downloads").toString();
        } else {
            return userHome;
        }
    }
}