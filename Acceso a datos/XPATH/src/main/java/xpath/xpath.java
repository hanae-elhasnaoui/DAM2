package xpath;

import java.io.IOException;
import java.util.Iterator;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;


public class xpath {
	public static void main(String[] args) {

		try {
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance ();

			DocumentBuilder db = dbf.newDocumentBuilder () ;
			
			Document xml = db.parse("src/tienda.xml");
			XPath xpathdoc=XPathFactory.newInstance().newXPath();
			String expresion="";
			NodeList resultList=(NodeList) xpathdoc.evaluate(expresion, xml,XPathConstants.NODESET);
			for (int i = 0; i < resultList.getLength(); i++) {
				
				System.out.println(resultList.item(i).getNodeValue());
			}
		} catch (ParserConfigurationException | SAXException | IOException e) {
			e.printStackTrace();
		} catch (XPathExpressionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
