package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Person extends NamedEntity {

    private String type;

    // variables de atributos
    //  de Person:
    private Integer id;
    //  de LastName:
    private String canon;   // compartido por nombre, apellido y titulo
    private String origin;  // compartido por nombre y apellido
    //  de FirstName:
    private String alternative;
    //  de Title:
    private Boolean professional;

    public Person(String name, int frequency, List<String> topicList, Map<String, String> attributes, String type){
        super(name, "Person", frequency, topicList, attributes);
        this.type = type;
        if (attributes != null) {
            if (attributes.get("ID") != null) {
                this.id = Integer.parseInt(attributes.get("ID"));
            } else {
                this.id = null;
            }
            this.canon = attributes.get("Canon");
            this.origin = attributes.get("Origin");
            this.alternative = attributes.get("Alternative");
            if (attributes.get("Professional") != null) {
                this.professional = attributes.get("Professional").equalsIgnoreCase("True");
            } else {
                this.professional = null;
            }
        }
    };

    public String getType() {
        return type;
    }

    public Integer getId() {
        return id;
    }

    public String getCanon() {
        return canon;
    }

    public String getOrigin() {
        return origin;
    }

    public String getAlternative() {
        return alternative;
    }

    public Boolean getProfessional() {
        return professional;
    }

 
    // con "@Override" no necesito castear en el print
    @Override       
    public void prettyPrint(){
        // Markdown table format
        System.out.println("|" + this.getName()  + "|" + this.getFrequency()  + "|" + this.getType()  + "|" + this.getTopicList()  + "|" + this.getAttributes()  + "|");
    }
    
}