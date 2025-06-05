import parser.*;
import scala.Tuple2;
import subscription.*;
import feed.Feed;
import feed.Article;
import httpRequest.httpRequester;
import namedEntity.heuristic.*;
import namedEntity.*;

import java.net.URI;
import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.apache.spark.storage.StorageLevel;
import org.apache.spark.api.java.StorageLevels;


public class FeedReaderMain {

	private static void printHelp(){
		System.out.println("Please, call this program in correct way: FeedReader [-neQ, -neR]");
		System.out.println("-neQ : Computes named entities, using quick heuristic");
		System.out.println("-neR : Computes named entities, using random heuristic");
	}

	// variable para implementar estadisticas de NE's 
	private static Map<String, NamedEntity> entitiesMap = new HashMap<String, NamedEntity>();

	// metodo para meter en entitiesMap TODAS las NE's de TODOS los articulos (y llevando la cuenta de las frecuencias)
	private static Map<String, NamedEntity> getOverallNEs(Article article){

        List<NamedEntity> articleEntityList = article.getNamedEntities();

        for (int i = 0; i < articleEntityList.size(); i++) {        // me fijo cada NamedEntity del articulo que estoy viendo

            NamedEntity actualEntity = articleEntityList.get(i);    // Entidad nombrada actual que estoy mirando

            if (entitiesMap.containsKey(actualEntity.getName())){	// Si ya habiamos encontrado dicha NE

                Integer prevAccumulatedFrec = entitiesMap.get(actualEntity.getName()).getFrequency();   // frecuencia que tenemos en el mapa general
                Integer actualEntFrec = actualEntity.getFrequency();                                    // frecuencia de la NE que tenemos

                // acumulo las frecuencias
                entitiesMap.get(actualEntity.getName()).setFrequency(prevAccumulatedFrec + actualEntFrec);
                
            } else {                                                // De lo contrario (es la 1er vez que vemos esta NamedEntity en todos los articulos)

                // agrego la nueva entidad con las entidades en general
                entitiesMap.put(actualEntity.getName(), actualEntity);

            }

        }

        return entitiesMap;
    }

	// Metodo para mostrar por pantalla TODAS las NE's (sin tener en cuenta nada)
	public static void prettyPrintAllNEs(){

        for (NamedEntity ne : entitiesMap.values()) {
            ne.prettyPrint();
        }
        System.out.println("");

    }

	// Metodo para mostrar por pantalla TODAS las NE's, organizadas por categoria
	public static void prettyPrintNEsByCategory(){
        List<NamedEntity> persons = new ArrayList<NamedEntity>();
        List<NamedEntity> organizations = new ArrayList<NamedEntity>();
        List<NamedEntity> locations = new ArrayList<NamedEntity>();
        List<NamedEntity> products = new ArrayList<NamedEntity>();
        List<NamedEntity> events = new ArrayList<NamedEntity>();
        List<NamedEntity> dates = new ArrayList<NamedEntity>();
        List<NamedEntity> others = new ArrayList<NamedEntity>();

        for (NamedEntity ne : entitiesMap.values()) {
            if (ne.getCategory() != null) {
                if (ne.getCategory().equalsIgnoreCase("Person")) {
                    persons.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Organization")) {
                    organizations.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Location")) {
                    locations.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Product")) {
                    products.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Event")) {
                    events.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Date")) {
                    dates.add(ne);
                } else if (ne.getCategory().equalsIgnoreCase("Other")) {
                    others.add(ne);
                } 
            } else {
                others.add(ne);
            }
        }

        System.out.println("\n**Quantity of named entities found:**");
		System.out.println("|" + "Category" + "|" + "Quantity of named entities" + "|");
		System.out.println("|" + "---" + "|" + "---" + "|");
        System.out.println("|" + "Persons: " + "|" + persons.size() + "|");
        System.out.println("|" + "Organizations: " + "|" + organizations.size() + "|");
        System.out.println("|" + "Locations: " + "|" + locations.size() + "|");
        System.out.println("|" + "Products: " + "|" + products.size() + "|");
        System.out.println("|" + "Events: " + "|" + events.size() + "|");
        System.out.println("|" + "Dates: " + "|" + dates.size() + "|");
        System.out.println("|" + "Others: " + "|" + others.size() + "|" + "\n");

		if (persons.size() != 0 || organizations.size() != 0 || locations.size() != 0 || products.size() != 0 || events.size() != 0 || dates.size() != 0 || others.size() != 0) {
				System.out.println("\n**Found named entities:**");
			}
			
		if (persons.size() != 0) {
			System.out.println("\n***Persons***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Type" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : persons) {
                ne.prettyPrint();
            }
        }
        if (organizations.size() != 0) {
            System.out.println("\n***Organizations***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : organizations) {
                ne.prettyPrint();
            }
        }
        if (locations.size() != 0) {
            System.out.println("\n***Locations***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Type" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : locations) {
                ne.prettyPrint();
            }
        }
        if (products.size() != 0) {
            System.out.println("\n***Products***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : products) {
                ne.prettyPrint();
            }
        }
        if (events.size() != 0) {
            System.out.println("\n***Events***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : events) {
                ne.prettyPrint();
            }
        }
        if (dates.size() != 0) {
            System.out.println("\n***Dates***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : dates) {
                ne.prettyPrint();
            }
        }
        if (others.size() != 0) {
            System.out.println("\n***Others***");
			// add Table format (for markdown)
			System.out.println("|" + "Named entity" + "|" + "Frecuency" + "|" + "Topics" + "|" + "Attributes" + "|");
			System.out.println("|" + "---" + "|" + "---" + "|" + "---" + "|" + "---" + "|");
            for (NamedEntity ne : others) {
                ne.prettyPrint();
            }
        }
    }
	
	public static void main(String[] args) {
		System.out.println("************* FeedReader version 1.0 *************");
		if (args.length == 0) {

			/*
			Leer el archivo de suscription por defecto;
			Llamar al httpRequester para obtenr el feed del servidor
			Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
			Llamar al constructor de Feed
			LLamar al prettyPrint del Feed para ver los articulos del feed en forma legible y amigable para el usuario
			*/

			// Parsear subscriptions.java
			SubscriptionParser subsParser = new SubscriptionParser();
			subsParser.parse("config/subscriptions.json", "config/subscriptions.json");
			Subscription subscriptions = subsParser.getSubscriptions();

			SparkSession spark = SparkSession
					.builder()
					.appName("FeedReader")
					.master("local[*]")
					.getOrCreate();

			JavaSparkContext sc = new JavaSparkContext(spark.sparkContext());

			// RDD donde voy a unir todas las feeds parseadas
			JavaRDD<Feed> allParsedFeeds = sc.emptyRDD();

			// por cada sub individual (de una misma pagina)
			for (int i = 0; i < subscriptions.getSubscriptionsList().size(); i++) {

				SingleSubscription actualSS = subscriptions.getSingleSubscription(i);

				// si es de tipo rss
				if (actualSS.getUrlType().equalsIgnoreCase("rss")) {

					List<String> urlsToDwnldAndParse = new ArrayList<String>();


					for (int j = 0; j < actualSS.getUlrParamsSize(); j++) {

						urlsToDwnldAndParse.add(actualSS.getFeedToRequest(j));	// OBTENGO LISTA DE URLS PARA PARALELIZAR

					}

					// paralelizo la lista de urls, obteniendo un RDD
					JavaRDD<String> urlRDD = sc.parallelize(urlsToDwnldAndParse);

					// hago las requests y parseos (en paralelo)
					JavaRDD<Feed> parsedFeeds = urlRDD.map(url -> {

						// Hago la request para la feed de la seccion de la pagina
						httpRequester requester = new httpRequester();
						String responseXML = requester.getFeedRss(url);


						// Parseo el string XML devuelto
						RssParser rssParser = new RssParser();
						rssParser.parse(responseXML, url);	// le paso el siteName con el cual crear el Feed dentro de RssParser

						// obtengo el objeto Feed para usar aca a partir del getter de RssParser
						Feed feed = rssParser.getFeedRSS();

						return feed;
					});

					// uno todo los RDD de feeds parseadas en un RDD (para seguir trabajando con RDDs y no hacer acciones innecesarias)
					allParsedFeeds = allParsedFeeds.union(parsedFeeds);
			
				} else if (actualSS.getUrlType().equalsIgnoreCase("reddit")) {
					// punto estrella sin implementar
				}
			}

			// Accion collect de TODAS las feeds parseadas, para imprimirlas
			List<Feed> feedsToPrint = allParsedFeeds.collect();
			for (Feed feed : feedsToPrint){
				// imprimo en pantalla un "divisor de feeds", para facilitar la lectura
				System.out.println(" ");
				System.out.println("**Feed:**");
				System.out.println("**" + feed.getSiteName() + "**");
				System.out.println(" ");

				// pretty printeo la feed
				feed.prettyPrint();
			}

			// Cierro el JavaSparkContext
			sc.close();
			// Cierro el sparkSession
			spark.stop();
		} else if (args.length == 1 && (args[0].equalsIgnoreCase("-neQ") || args[0].equalsIgnoreCase("-neR"))){
			
			/*
			Leer el archivo de suscription por defecto;
			Llamar al httpRequester para obtenr el feed del servidor
			Llamar al Parser especifico para extrar los datos necesarios por la aplicacion 
			Llamar al constructor de Feed
			Llamar a la heuristica para que compute las entidades nombradas de cada articulos del feed
			LLamar al prettyPrint de la tabla de entidades nombradas del feed.
			 */

			
			// Parsear subscriptions.java
			SubscriptionParser subsParser = new SubscriptionParser();
			subsParser.parse("config/subscriptions.json", "config/subscriptions.json");
			Subscription subscriptions = subsParser.getSubscriptions();

			SparkSession spark = SparkSession
					.builder()
					.appName("FeedReader")
					.master("local[*]")
					.getOrCreate();

			JavaSparkContext sc = new JavaSparkContext(spark.sparkContext());

			// RDD donde voy a unir todas las feeds parseadas
			JavaRDD<Feed> allParsedFeeds = sc.emptyRDD();

			// por cada sub individual (de una misma pagina)
			for (int i = 0; i < subscriptions.getSubscriptionsList().size(); i++) {

				SingleSubscription actualSS = subscriptions.getSingleSubscription(i);

				// si es de tipo rss
				if (actualSS.getUrlType().equalsIgnoreCase("rss")) {

					List<String> urlsToDwnldAndParse = new ArrayList<String>();


					for (int j = 0; j < actualSS.getUlrParamsSize(); j++) {

						urlsToDwnldAndParse.add(actualSS.getFeedToRequest(j));	// OBTENGO LISTA DE URLS PARA PARALELIZAR

					}

					// paralelizo la lista de urls, obteniendo un RDD
					JavaRDD<String> urlRDD = sc.parallelize(urlsToDwnldAndParse);

					// hago las requests y parseos (en paralelo)
					JavaRDD<Feed> parsedFeeds = urlRDD.map(url -> {

						// Hago la request para la feed de la seccion de la pagina
						httpRequester requester = new httpRequester();
						String responseXML = requester.getFeedRss(url);


						// Parseo el string XML devuelto
						RssParser rssParser = new RssParser();
						rssParser.parse(responseXML, url);	// le paso el siteName con el cual crear el Feed dentro de RssParser

						// obtengo el objeto Feed para usar aca a partir del getter de RssParser
						Feed feed = rssParser.getFeedRSS();

						return feed;
					});

					// uno todo los RDD de feeds parseadas en un RDD (para seguir trabajando con RDDs y no hacer acciones innecesarias)
					allParsedFeeds = allParsedFeeds.union(parsedFeeds);
			
				} else if (actualSS.getUrlType().equalsIgnoreCase("reddit")) {
					// punto estrella sin implementar
				}
			}

			// Accion collect de TODAS las feeds parseadas, para imprimirlas antes de empezar con las NEs
			List<Feed> feedsToPrint = allParsedFeeds.collect();
			for (Feed feed : feedsToPrint){
				// imprimo en pantalla un "divisor de feeds", para facilitar la lectura
				System.out.println(" ");
				System.out.println("**Feed:**");
				System.out.println("**" + feed.getSiteName() + "**");
				System.out.println(" ");

				// pretty printeo la feed
				feed.prettyPrint();
			}

			// "aplano" las listas de articulos de todos los feeds parseados, para tener un solo RDD con todos los articulos
			JavaRDD<Article> allArticlesRDD = allParsedFeeds.flatMap(feed -> {
				List<Article> arts = feed.getArticleList();
				if (arts != null){
					return arts.iterator();
				} else {
					return Collections.<Article>emptyList().iterator();
				}
			});

			// Obtengo la heuristica a usar segun el parametro pasado al programa
			Heuristic heuristic;
			if (args[0].equalsIgnoreCase("-neQ")) {
						
				heuristic = new QuickHeuristic();

			} else {

				heuristic = new RandomHeuristic();

			}


			// Obtengo un RDD con todas las EntityList de todos los articulos
			JavaRDD<List<NamedEntity>> allEntitiesListsRDD = allArticlesRDD.map(art -> {
				art.computeNamedEntities(heuristic);

				return art.getNamedEntities();
			});

			// "aplano" todas las NEs de todos los articulos en un solo RDD con un par (entidad, conteoTotal)
			//	obteniendo el conteo total con el "reduceByKey"
			JavaPairRDD<String, Integer> allNEsCountRDD = allEntitiesListsRDD.flatMapToPair(neList -> {
				List<Tuple2<String, Integer>> namedEntities = new ArrayList<Tuple2<String, Integer>>();
				for (NamedEntity ne : neList){
					namedEntities.add(new Tuple2<String, Integer>(ne.getName(), ne.getFrequency()));
				}
				return namedEntities.iterator();
			})
			.reduceByKey((frec1, frec2) -> {
				return frec1 + frec2;
			});

			// Accion de coleccion para obtener todos los pares en una lista y poder imprimirlos de forma ordenada
			List<Tuple2<String, Integer>> allNEsCount = allNEsCountRDD.collect();

			// imprimo entidades nombradas como se especifica en el enunciado
			for (Tuple2<String, Integer> ne : allNEsCount){
				System.out.println(ne._1 + ": " + ne._2);
			}

			// Cierro el JavaSparkContext
			sc.close();
			// Cierro el sparkSession
			spark.stop();

		}else {
			printHelp();
		}
	}

}
