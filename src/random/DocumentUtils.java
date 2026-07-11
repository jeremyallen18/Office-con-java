/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package random;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Utilidades para generar documentos Word (.rtf), PDF (.pdf) y Excel (.xlsx)
 * usando únicamente clases del JDK (sin librerías externas como Apache POI o
 * iText, ya que el proyecto no las tiene configuradas en el classpath).
 *
 * @author jerem
 */
public final class DocumentUtils {

    private DocumentUtils() {
    }

    // ------------------------------------------------------------------
    // WORD (.rtf) - El Rich Text Format es texto plano y lo abre Word.
    // ------------------------------------------------------------------
    public static void saveAsRtf(File file, String titulo, String texto, int fontSize) throws IOException {
        int tituloTwips = (fontSize + 8) * 2;
        int textoTwips = fontSize * 2;

        StringBuilder rtf = new StringBuilder();
        rtf.append("{\\rtf1\\ansi\\ansicpg1252\\deff0\n");
        rtf.append("{\\fonttbl{\\f0\\fswiss Arial;}}\n");
        rtf.append("\\pard\\f0\\fs").append(tituloTwips).append("\\b ").append(escapeRtf(titulo)).append("\\b0\\par\n");
        rtf.append("\\pard\\f0\\fs").append(textoTwips).append(' ').append(escapeRtf(texto)).append("\\par\n");
        rtf.append("}");

        Files.write(file.toPath(), rtf.toString().getBytes(StandardCharsets.US_ASCII));
    }

    private static String escapeRtf(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c == '\\' || c == '{' || c == '}') {
                sb.append('\\').append(c);
            } else if (c == '\n') {
                sb.append("\\par\n");
            } else if (c == '\r') {
                // ignore, \n ya genera el salto de párrafo
            } else if (c < 128) {
                sb.append(c);
            } else {
                sb.append("\\u").append((int) c).append('?');
            }
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // PDF (.pdf) - PDF mínimo válido escrito a mano (una página, Helvetica).
    // ------------------------------------------------------------------
    public static void saveAsPdf(File file, String titulo, String texto, int fontSize) throws IOException {
        Charset cp1252 = Charset.forName("windows-1252");
        double pageWidth = 612;
        double margin = 50;
        List<String> lineas = wrapText(texto, fontSize, pageWidth - margin * 2);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        List<Integer> offsets = new ArrayList<>();
        offsets.add(0); // objeto 0 (libre), placeholder

        writeAscii(out, "%PDF-1.4\n");

        offsets.add(out.size());
        writeAscii(out, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

        offsets.add(out.size());
        writeAscii(out, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

        offsets.add(out.size());
        writeAscii(out, "3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] "
                + "/Resources << /Font << /F1 4 0 R >> >> /Contents 5 0 R >>\nendobj\n");

        offsets.add(out.size());
        writeAscii(out, "4 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica "
                + "/Encoding /WinAnsiEncoding >>\nendobj\n");

        int tituloSize = fontSize + 8;
        int leading = fontSize + 4;

        StringBuilder content = new StringBuilder();
        content.append("BT\n/F1 ").append(tituloSize).append(" Tf\n50 740 Td\n(")
                .append(escapePdfText(titulo)).append(") Tj\nET\n");

        content.append("BT\n/F1 ").append(fontSize).append(" Tf\n50 700 Td\n");
        boolean primera = true;
        for (String linea : lineas) {
            if (!primera) {
                content.append("0 -").append(leading).append(" Td\n");
            }
            content.append("(").append(escapePdfText(linea)).append(") Tj\n");
            primera = false;
        }
        content.append("ET\n");

        byte[] contentBytes = content.toString().getBytes(cp1252);

        offsets.add(out.size());
        writeAscii(out, "5 0 obj\n<< /Length " + contentBytes.length + " >>\nstream\n");
        out.write(contentBytes);
        writeAscii(out, "\nendstream\nendobj\n");

        int xrefStart = out.size();
        int totalObjs = 6;
        writeAscii(out, "xref\n0 " + totalObjs + "\n");
        writeAscii(out, "0000000000 65535 f \n");
        for (int i = 1; i < totalObjs; i++) {
            writeAscii(out, String.format("%010d 00000 n \n", offsets.get(i)));
        }
        writeAscii(out, "trailer\n<< /Size " + totalObjs + " /Root 1 0 R >>\nstartxref\n"
                + xrefStart + "\n%%EOF");

        Files.write(file.toPath(), out.toByteArray());
    }

    private static void writeAscii(ByteArrayOutputStream out, String s) throws IOException {
        out.write(s.getBytes(StandardCharsets.ISO_8859_1));
    }

    private static String escapePdfText(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '\\' || c == '(' || c == ')') {
                sb.append('\\');
            }
            sb.append(c);
        }
        return sb.toString();
    }

    private static List<String> wrapText(String text, int fontSize, double availableWidth) {
        List<String> lineas = new ArrayList<>();
        double avgCharWidth = fontSize * 0.5;
        int maxChars = Math.max(10, (int) (availableWidth / avgCharWidth));

        for (String parrafo : text.split("\n", -1)) {
            if (parrafo.isEmpty()) {
                lineas.add("");
                continue;
            }
            StringBuilder linea = new StringBuilder();
            for (String palabra : parrafo.split(" ")) {
                if (linea.length() > 0 && linea.length() + palabra.length() + 1 > maxChars) {
                    lineas.add(linea.toString());
                    linea = new StringBuilder();
                }
                if (linea.length() > 0) {
                    linea.append(" ");
                }
                linea.append(palabra);
            }
            lineas.add(linea.toString());
        }
        return lineas;
    }

    // ------------------------------------------------------------------
    // EXCEL (.xlsx) - Libro OOXML mínimo (zip + xml) sin dependencias.
    // ------------------------------------------------------------------
    public static void saveAsXlsx(File file, String titulo, String texto, int fontSize, String[][] celdas)
            throws IOException {
        int tituloSize = fontSize + 6;

        String contentTypes = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                + "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/>"
                + "<Override PartName=\"/xl/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml\"/>"
                + "</Types>";

        String relsRoot = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/>"
                + "</Relationships>";

        String workbookXml = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" "
                + "xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                + "<sheets><sheet name=\"Hoja1\" sheetId=\"1\" r:id=\"rId1\"/></sheets>"
                + "</workbook>";

        String workbookRels = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/>"
                + "<Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\" Target=\"styles.xml\"/>"
                + "</Relationships>";

        String stylesXml = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<styleSheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                + "<fonts count=\"3\">"
                + "<font><sz val=\"11\"/><name val=\"Calibri\"/></font>"
                + "<font><b/><sz val=\"" + tituloSize + "\"/><name val=\"Calibri\"/></font>"
                + "<font><sz val=\"" + fontSize + "\"/><name val=\"Calibri\"/></font>"
                + "</fonts>"
                + "<fills count=\"1\"><fill><patternFill patternType=\"none\"/></fill></fills>"
                + "<borders count=\"1\"><border/></borders>"
                + "<cellStyleXfs count=\"1\"><xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\"/></cellStyleXfs>"
                + "<cellXfs count=\"3\">"
                + "<xf numFmtId=\"0\" fontId=\"0\" fillId=\"0\" borderId=\"0\" xfId=\"0\"/>"
                + "<xf numFmtId=\"0\" fontId=\"1\" fillId=\"0\" borderId=\"0\" xfId=\"0\" applyFont=\"1\"/>"
                + "<xf numFmtId=\"0\" fontId=\"2\" fillId=\"0\" borderId=\"0\" xfId=\"0\" applyFont=\"1\"/>"
                + "</cellXfs>"
                + "</styleSheet>";

        String sheetXml = buildSheetXml(titulo, texto, celdas);

        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(file))) {
            writeZipEntry(zos, "[Content_Types].xml", contentTypes);
            writeZipEntry(zos, "_rels/.rels", relsRoot);
            writeZipEntry(zos, "xl/workbook.xml", workbookXml);
            writeZipEntry(zos, "xl/_rels/workbook.xml.rels", workbookRels);
            writeZipEntry(zos, "xl/styles.xml", stylesXml);
            writeZipEntry(zos, "xl/worksheets/sheet1.xml", sheetXml);
        }
    }

    private static String buildSheetXml(String titulo, String texto, String[][] celdas) {
        StringBuilder rows = new StringBuilder();

        rows.append("<row r=\"1\"><c r=\"A1\" t=\"inlineStr\" s=\"1\"><is><t>")
                .append(xmlEscape(titulo)).append("</t></is></c></row>");

        rows.append("<row r=\"3\"><c r=\"A3\" t=\"inlineStr\" s=\"2\"><is><t>")
                .append(xmlEscape(texto)).append("</t></is></c></row>");

        int startRow = 5;
        if (celdas != null) {
            for (int r = 0; r < celdas.length; r++) {
                StringBuilder row = new StringBuilder();
                row.append("<row r=\"").append(startRow + r).append("\">");
                for (int c = 0; c < celdas[r].length; c++) {
                    String valor = celdas[r][c] == null ? "" : celdas[r][c];
                    if (!valor.isEmpty()) {
                        row.append("<c r=\"").append(colLetter(c)).append(startRow + r)
                                .append("\" t=\"inlineStr\" s=\"2\"><is><t>")
                                .append(xmlEscape(valor)).append("</t></is></c>");
                    }
                }
                row.append("</row>");
                rows.append(row);
            }
        }

        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n"
                + "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\">"
                + "<sheetData>" + rows + "</sheetData></worksheet>";
    }

    private static String colLetter(int index) {
        // Suficiente para hasta 26 columnas (A-Z), que es el máximo permitido en el formulario.
        return String.valueOf((char) ('A' + (index % 26)));
    }

    private static String xmlEscape(String s) {
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    private static void writeZipEntry(ZipOutputStream zos, String name, String content) throws IOException {
        zos.putNextEntry(new ZipEntry(name));
        zos.write(content.getBytes(StandardCharsets.UTF_8));
        zos.closeEntry();
    }
}
