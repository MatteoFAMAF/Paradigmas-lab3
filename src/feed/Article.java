package feed;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;
import namedEntity.heuristic.Heuristic;
import namedEntity.Categories.*;

/*Esta clase modela el contenido de un articulo (ie, un item en el caso del rss feed) */

public class Article implements Serializable{
	private String title;
	private String text;
	private Date publicationDate;
	private String link;
	
	private List<NamedEntity> namedEntityList = new ArrayList<NamedEntity>();
	
	
	public Article(String title, String text, Date publicationDate, String link) {
		super();
		this.title = title;
		this.text = text;
		this.publicationDate = publicationDate;
		this.link = link;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Date getPublicationDate() {
		return publicationDate;
	}

	public void setPublicationDate(Date publicationDate) {
		this.publicationDate = publicationDate;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}
	
	@Override
	public String toString() {
		return "Article [title=" + title + ", text=" + text + ", publicationDate=" + publicationDate + ", link=" + link
				+ "]";
	}
	
	
	
	public NamedEntity getNamedEntity(String namedEntity){
		for (NamedEntity n: namedEntityList){
			if (n.getName().compareTo(namedEntity) == 0){				
				return n;
			}
		}
		return null;
	}
	
	public void computeNamedEntities(Heuristic h){
		String text = this.getTitle() + " " +  this.getText();  
			
		String charsToRemove = ".,;:()'!?\n";
		for (char c : charsToRemove.toCharArray()) {
			text = text.replace(String.valueOf(c), "");
		}
			
		for (String s: text.split(" ")) {
			if (h.isEntity(s)){
				NamedEntity ne = this.getNamedEntity(s);
				if (ne == null) {
					// Adapto la funcion de computar NE's a mis modificaciones en NamedEntity
					if (h.getCategory(s) == null){
						// Categoria asignada "Other" por no estar en la BD
						NamedEntity newNE = new Other(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("FirstName") || h.getCategory(s).equalsIgnoreCase("LastName") || h.getCategory(s).equalsIgnoreCase("Title")) {
						NamedEntity newNE = new Person(s, 1, h.getTopics(s), h.getAttributes(s), h.getCategory(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Country") || h.getCategory(s).equalsIgnoreCase("City") || h.getCategory(s).equalsIgnoreCase("Address") || h.getCategory(s).equalsIgnoreCase("OtherLocation")){
						NamedEntity newNE = new Location(s, 1, h.getTopics(s), h.getAttributes(s), h.getCategory(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Organization")){
						NamedEntity newNE = new Organization(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Product")){
						NamedEntity newNE = new Product(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Event")){
						NamedEntity newNE = new Event(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Date")){
						NamedEntity newNE = new namedEntity.Categories.Date(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					} else if (h.getCategory(s).equalsIgnoreCase("Other")) {					// Categoria "Other" en BD
						NamedEntity newNE = new Other(s, 1, h.getTopics(s), h.getAttributes(s));
						this.namedEntityList.add(newNE);
					}

				}else {
					ne.incFrequency();
				}
			}
		} 
	}

	// getter de la lista de NE's
	public List<NamedEntity> getNamedEntities(){
		return namedEntityList;
	}
	
	public void prettyPrint() {
		System.out.println("**********************************************************************************************");
		System.out.println("Title: " + this.getTitle());
		System.out.println("Publication Date: " + this.getPublicationDate());
		System.out.println("Link: " + this.getLink());
		System.out.println("Text: " + this.getText());
		System.out.println("**********************************************************************************************");
		
	}
	
	public static void main(String[] args) {
		  Article a = new Article("This Historically Black University Created Its Own Tech Intern Pipeline",
			  "A new program at Bowie State connects computing students directly with companies, bypassing an often harsh Silicon Valley vetting process",
			  new Date(),
			  "https://www.nytimes.com/2023/04/05/technology/bowie-hbcu-tech-intern-pipeline.html"
			  );
		 
		  a.prettyPrint();
	}
	
	
}



