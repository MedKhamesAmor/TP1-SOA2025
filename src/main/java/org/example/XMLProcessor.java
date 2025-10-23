import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class XMLProcessor {
    public static void main(String[] args) {
        try {
            String xmlFilePath = "src/main/resources/Biblio.xml";
            String xsdFilePath = "src/main/resources/Biblio.xsd";

            System.out.println("\n=== VALIDATION XML/XSD ===");
            boolean isValid = validateXMLAgainstXSD(xmlFilePath, xsdFilePath);
            System.out.println("Résultat validation: " + (isValid ? "SUCCÈS" : "ÉCHEC"));

            if (isValid) {

                System.out.println("\n=== REQUÊTES XPATH ===");
                executeXPathQueries(xmlFilePath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean validateXMLAgainstXSD(String xmlFilePath, String xsdFilePath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsdFilePath));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xmlFilePath)));
            System.out.println("Validation terminée avec succès");
            return true;
        } catch (Exception e) {
            System.out.println("Erreur de validation: " + e.getMessage());
            return false;
        }
    }

    public static void executeXPathQueries(String xmlFilePath) {
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(new File(xmlFilePath));
            doc.getDocumentElement().normalize();

            XPath xPath = XPathFactory.newInstance().newXPath();


            String expression1 = "//Livre/titre";
            NodeList nodeList1 = (NodeList) xPath.compile(expression1).evaluate(doc, XPathConstants.NODESET);
            System.out.println("Tous les titres de livres:");
            for (int i = 0; i < nodeList1.getLength(); i++) {
                System.out.println(" - " + nodeList1.item(i).getTextContent());
            }


            String expression2 = "//Livre[annee > 1900]/titre";
            NodeList nodeList2 = (NodeList) xPath.compile(expression2).evaluate(doc, XPathConstants.NODESET);
            System.out.println("\nLivres publiés après 1900:");
            for (int i = 0; i < nodeList2.getLength(); i++) {
                System.out.println(" - " + nodeList2.item(i).getTextContent());
            }


            String expression3 = "//Livre/auteur";
            NodeList nodeList3 = (NodeList) xPath.compile(expression3).evaluate(doc, XPathConstants.NODESET);
            System.out.println("\nAuteurs des livres:");
            for (int i = 0; i < nodeList3.getLength(); i++) {
                System.out.println(" - " + nodeList3.item(i).getTextContent());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}