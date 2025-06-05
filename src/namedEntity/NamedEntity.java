package namedEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*Esta clase modela la nocion de entidad nombrada*/

public class NamedEntity implements Serializable{
	String name;
	String category; 
	int frequency;

	// añado variables para los atributos y temas
	Map<String, String> attributes = new HashMap<String, String>();
	List<String> topicList = new ArrayList<String>();
	
	public NamedEntity(String name, String category, int frequency, List<String> topicList, Map<String, String> attributes) {
		super();
		this.name = name;
		this.category = category;
		this.frequency = frequency;
		this.topicList = topicList;
		this.attributes = attributes;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// correccion, el esqueleto estaba mal
	public String getCategory() {
		return category;
	}

	// correccion, el esqueleto estaba mal
	public void setCategory(String category) {
		this.category = category;
	}

	public int getFrequency() {
		return frequency;
	}

	public void setFrequency(int frequency) {
		this.frequency = frequency;
	}

	public void incFrequency() {
		this.frequency++;
	}

	// agrego getters y setters para las variables de atributos y temas
	public Map<String, String> getAttributes() {
		return attributes;
	}

	public void setAttributes(Map<String, String> attributes) {
		this.attributes = attributes;
	}

	public List<String> getTopicList() {
		return topicList;
	}

	public void setTopicList(List<String> topicList) {
		this.topicList = topicList;
	}

	@Override
	public String toString() {
		return "ObjectNamedEntity [name=" + name + ", frequency=" + frequency + "]";
	}
	public void prettyPrint(){
		// Markdown table format
		System.out.println("|" + this.getName()  + "|" + this.getFrequency()  + "|" + this.getTopicList()  + "|" + this.getAttributes()  + "|");
	}
	
	
}



