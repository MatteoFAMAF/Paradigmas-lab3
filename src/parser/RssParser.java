package parser;

import java.io.ByteArrayInputStream;
import java.text.SimpleDateFormat;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import feed.*;

/* Esta clase implementa el parser de feed de tipo rss (xml)
 * https://www.tutorialspoint.com/java_xml/java_dom_parse_document.htm 
 * */

public class RssParser extends GeneralParser {

    private Feed feedRSS;

    public Feed getFeedRSS() {
        return feedRSS;
    }

    private void parseXML(Element rssElement){

        // obtengo los hijos dentro del primer elemento "<rss>"
        NodeList hijosDeRss = rssElement.getChildNodes();

        Node channelNode = null;

        for (Integer i=0; i < hijosDeRss.getLength(); i++){
            if (hijosDeRss.item(i).getNodeName().equalsIgnoreCase("channel")){   // obtengo el nodo channel (sin asumir que esta en la 2da
                                                                                               //  posicion por los nodos vacios esos)
            channelNode = hijosDeRss.item(i);
            }
        }

        if (channelNode != null){
            // ahora obtengo la lista de nodos hijos en channel
            NodeList channelChildsList = channelNode.getChildNodes();
        
            // Ahora itero sobre la lista de hijos de channel (supongo que los datos title, etc. de la seccion de Business como tal (osea, lo de channel) no lo tomo ya que no es 
            //  un articulo)
            for (int i = 0; i < channelChildsList.getLength(); i++) {
        
                Node actualNode = channelChildsList.item(i);    // elemento actual (al principio van a ser lo de title, etc. de channel, nos interesan los elementos <item> nomas creo)
        
                if (actualNode.getNodeType() == Node.ELEMENT_NODE) {    // si el tipo de nodo es un elemento, entonces:
        
                    if (actualNode.getNodeName() == "item") {
                        
                        try{
                            // casteo para que el Node sea un Element, necesito el elemento por el metodo "getElementsByTagName" para agarrar lo que me interesa.
                            Element actNodeElement = (Element) actualNode;
            
                            // obtengo el contenido del elemento "title"
                            String artTitle = "";
                            if (actNodeElement.getElementsByTagName("title").item(0) != null){
                                artTitle = actNodeElement.getElementsByTagName("title").item(0).getTextContent();
                            }
                                // NOTA: aca lo que hago es agarrar solo aquellos elementos que tienen como nombre de elemento "title", que cada articulo tiene solo 1 titulo, por lo que
                                //  siempre voy a obtener una NodeList con un solo node, de ahi agarro el elem 0 por obvias razones, y finalmente obtengo el texto que contiene el elemento
            
                            // obtengo el contenido del elemento "description"
                            String artDesc = "";
                            if (actNodeElement.getElementsByTagName("description").item(0) != null){
                                artDesc = actNodeElement.getElementsByTagName("description").item(0).getTextContent();
                            }
                                // misma logica que antes
            
                            // obtengo el contenido del elemento "pubDate" (OJO: al usar getElementsByTagName obtengo un STRING, y necesito una DATE)
                            Date artPubDate = null;
                            if (actNodeElement.getElementsByTagName("pubDate").item(0) != null){
                                String pubDateStr = actNodeElement.getElementsByTagName("pubDate").item(0).getTextContent(); 
                                SimpleDateFormat formatter = new SimpleDateFormat("EEE, d MMM yyyy H:m:s", Locale.ENGLISH);
                                artPubDate = formatter.parse(pubDateStr);
                                    // NOTA: misma cosa, nomas que tuve que dar formato y parsear el string para obtener una Date de eso 
                                    // IMPORTANTE: es Date de java.util.Date, porque es el que usa Article.java (y hay mas tipos Date)
                            }
            
                            // obtengo el contenido del elemento "link"
                            String artLink = "";
                            if (actNodeElement.getElementsByTagName("link").item(0) != null){
                                artLink = actNodeElement.getElementsByTagName("link").item(0).getTextContent();
                            }
            
                            // Creo el objeto articulo y le pongo lo que obtuve
                            Article article = new Article(artTitle, artDesc, artPubDate, artLink);
                            
                            // Añado el articulo al Feed rss de la URL que estamos parseando
                            feedRSS.addArticle(article);
    
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

    }

    private void parseAtom(Element feedElement){
        // ahora obtengo la lista de nodos hijos en <feed>
        NodeList feedChildList = feedElement.getChildNodes();
    
        for (int i = 0; i < feedChildList.getLength(); i++) {
    
            Node actualNode = feedChildList.item(i);    // elemento actual (al principio van a ser lo de title, etc. de channel, nos interesan los elementos <item> nomas creo)
            
            if (actualNode.getNodeType() == Node.ELEMENT_NODE) {    // si el tipo de nodo es un elemento, entonces:
    
                if (actualNode.getNodeName() == "entry") {   // elemento <entry>
                    
                    try{
                        // casteo para que el Node sea un Element, necesito el elemento por el metodo "getElementsByTagName" para agarrar lo que me interesa.
                        Element actNodeElement = (Element) actualNode;
        
                        // obtengo el contenido del elemento "title"
                        String artTitle = actNodeElement.getElementsByTagName("title").item(0).getTextContent();
                            // NOTA: aca lo que hago es agarrar solo aquellos elementos que tienen como nombre de elemento "title", que cada articulo tiene solo 1 titulo, por lo que
                            //  siempre voy a obtener una NodeList con un solo node, de ahi agarro el elem 0 por obvias razones, y finalmente obtengo el texto que contiene el elemento
        
                        // obtengo el contenido del elemento "description"
                        String artDesc = actNodeElement.getElementsByTagName("content").item(0).getTextContent();
                            // misma logica que antes
        
                        // obtengo el contenido del elemento "pubDate" (OJO: al usar getElementsByTagName obtengo un STRING, y necesito una DATE)
                        // PARSEO DISTINTO A COMO EN LOS OTROS XML, porque aca las fechas tienen este formato (y esta API que uso aca es mas moderna supuestamente
                        //  y maneja ambos de los formatos que hay):
                        // 2025-06-02T00:00:00.000Z     (de la url about.gitlab)
                        // 2025-06-01T11:00:35+00:00    (de la url de reddit)
                        String pubDateStr = actNodeElement.getElementsByTagName("published").item(0).getTextContent(); 
                        Date artPubDate = Date.from(OffsetDateTime.parse(pubDateStr).toInstant());
                            // NOTA: misma cosa, nomas que tuve que dar formato y parsear el string para obtener una Date de eso 
                            // IMPORTANTE: es Date de java.util.Date, porque es el que usa Article.java (y hay mas tipos Date)
        
                        // obtengo el contenido del elemento "link"
                        String artLink = actNodeElement.getElementsByTagName("link").item(0).getAttributes().item(0).getTextContent();

                        // Creo el objeto articulo y le pongo lo que obtuve
                        Article article = new Article(artTitle, artDesc, artPubDate, artLink);
                        
                        // Añado el articulo al Feed rss de la URL que estamos parseando
                        feedRSS.addArticle(article);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public void parse(String strResponse, String feedRSSsiteName){

        // creo la feed donde voy a meter los articulos de la misma (una feed es por seccion, no por pagina, es decir nytimes/bussines != nytimes/technology)
        this.feedRSS = new Feed(feedRSSsiteName);

        // If necesario por si alguna url NO devuelve una response (por ejemplo, por timeout)
        if (strResponse != null){
            
            try {
                // Creo el DocumentBuilder para crear un documento a partir del xml
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder documentBuilder = factory.newDocumentBuilder();
    
                StringBuilder xmlBuilder = new StringBuilder();
                xmlBuilder.append(strResponse);   // response (el txt xml)
                ByteArrayInputStream input = new ByteArrayInputStream( xmlBuilder.toString().getBytes("UTF-8") );
    
                // Uso el DocumentBuilder para parsear el input y obtener asi un Document del cual puedo rescatar lo que me interesa
                Document xmlDoc = documentBuilder.parse(input);
    
                xmlDoc.getDocumentElement().normalize();
    
                // Rescato lo que interesa (title, description, pubDate, link) y lo asigno a su correspondiente Article
                    // Primero agarro el elemento sobre el cual quiero iterar en sus nodos hijos (channel)
                Element firsElement = xmlDoc.getDocumentElement();  // elemento "rss"

                if (firsElement.getNodeName().equalsIgnoreCase("rss")){
                    // es xml
                    parseXML(firsElement);
                } else if (firsElement.getNodeName().equalsIgnoreCase("feed")){
                    // es atom
                    parseAtom(firsElement);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }

}
