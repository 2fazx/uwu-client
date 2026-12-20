package dev.uwuclient.e.l;

import dev.uwuclient.loader.api.winter.B0;
import java.io.StringReader;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

final class u {
   private u() {
   }

   static p parse(String var0) {
      if (var0.isBlank()) {
         return p.NONE;
      } else {
         try {
            DocumentBuilderFactory var1 = DocumentBuilderFactory.newInstance();
            var1.setNamespaceAware(true);
            var1.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            var1.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            var1.setFeature("http://xml.org/sax/features/external-general-entities", false);
            var1.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            var1.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
            var1.setAttribute("http://javax.xml.XMLConstants/property/accessExternalSchema", "");
            var1.setXIncludeAware(false);
            var1.setExpandEntityReferences(false);
            DocumentBuilder var2 = var1.newDocumentBuilder();
            var2.setErrorHandler(new DefaultHandler() {
               @Override
               public void fatalError(SAXParseException var1) throws SAXParseException {
                  throw var1;
               }
            });
            Document var3 = var2.parse(new InputSource(new StringReader(var0)));
            NodeList var4 = var3.getElementsByTagNameNS("*", "p");
            StringBuilder var5 = new StringBuilder();

            for (int var6 = 0; var6 < var4.getLength(); var6++) {
               Element var7 = (Element)var4.item(var6);
               long var8 = time(var7.getAttribute("begin"));
               if (var8 >= 0L && !excluded(var7)) {
                  var5.append(stamp(var8, '[', ']')).append(stamp(var8, '<', '>'));
                  append(var7, var5, var8);
                  var5.append('\n');
               }
            }

            return B0.m435(var5.toString());
         } catch (Exception var10) {
            throw new IllegalArgumentException("Invalid TTML lyrics");
         }
      }
   }

   private static boolean excluded(Element var0) {
      for (int var1 = 0; var1 < var0.getAttributes().getLength(); var1++) {
         Node var2 = var0.getAttributes().item(var1);
         if ("role".equals(var2.getLocalName())) {
            String var3 = var2.getNodeValue();
            return var3.equals("x-translation") || var3.equals("x-roman") || var3.equals("x-bg");
         }
      }

      return false;
   }

   private static void append(Node var0, StringBuilder var1, long var2) {
      for (Node var4 = var0.getFirstChild(); var4 != null; var4 = var4.getNextSibling()) {
         if (var4 instanceof Element var5) {
            if (!excluded(var5)) {
               long var6 = time(var5.getAttribute("begin"));
               if (var6 >= var2) {
                  var1.append(stamp(var6, '<', '>'));
               }

               if ("br".equals(var5.getLocalName())) {
                  var1.append(' ');
               } else {
                  append(var5, var1, var2);
               }
            }
         } else if (var4.getNodeType() == 3 || var4.getNodeType() == 4) {
            var1.append(var4.getNodeValue().replaceAll("\\s+", " "));
         }
      }
   }

   static long time(String var0) {
      try {
         String var1 = var0.strip();
         double var2;
         if (var1.endsWith("ms")) {
            var2 = Double.parseDouble(var1.substring(0, var1.length() - 2)) / 1000.0;
         } else {
            if (var1.endsWith("s")) {
               var1 = var1.substring(0, var1.length() - 1);
            }

            String[] var4 = var1.split(":", -1);
            if (var4.length > 3) {
               return -1L;
            }

            var2 = 0.0;

            for (String var8 : var4) {
               double var9 = Double.parseDouble(var8);
               if (var9 < 0.0) {
                  return -1L;
               }

               var2 = var2 * 60.0 + var9;
            }
         }

         return Double.isFinite(var2) && var2 >= 0.0 && var2 <= 86400.0 ? Math.round(var2 * 1000.0) : -1L;
      } catch (NumberFormatException var11) {
         return -1L;
      }
   }

   private static String stamp(long var0, char var2, char var3) {
      return String.format(Locale.ROOT, "%c%02d:%02d.%03d%c", var2, var0 / 60000L, var0 / 1000L % 60L, var0 % 1000L, var3);
   }
}
