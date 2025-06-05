package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Location extends NamedEntity {

    private String type;

    // variables de atributos
    //  de Country:
    private Integer population;      // compartida por city y country
    private String officialLanguage;
    //  de City:
    private String country;
    private Boolean capital;
    //  de Address:
    private String city;
    //  de Other:
    private String comments;



    public Location(String name, int frequency, List<String> topicList, Map<String, String> attributes, String type){
        super(name, "Location", frequency, topicList, attributes);
        this.type = type;
        if (attributes != null) {
            if (attributes.get("Population") != null) {
                this.population = Integer.parseInt(attributes.get("Population"));
            } else {
                this.population = null;
            }
            this.officialLanguage = attributes.get("OfficialLanguage");
            this.country = attributes.get("Country");
            if (attributes.get("Capital") != null) {
                this.capital = attributes.get("Capital").equalsIgnoreCase("True");
            } else {
                this.capital = null;
            }
            this.city = attributes.get("City");
            this.comments = attributes.get("Comments");
        }
        
    };

    public String getType() {
        return type;
    }

    // con "@Override" no necesito castear en el print
    @Override
    public void prettyPrint(){
        // Markdown table format
        System.out.println("|" + this.getName()  + "|" + this.getFrequency()  + "|" + this.getType()  + "|" + this.getTopicList()  + "|" + this.getAttributes()  + "|");
    }

    public Integer getPopulation() {
        return population;
    }

    public String getOfficialLanguage() {
        return officialLanguage;
    }

    public String getCountry() {
        return country;
    }

    public Boolean getCapital() {
        return capital;
    }

    public String getCity() {
        return city;
    }

    public String getComments() {
        return comments;
    }

}