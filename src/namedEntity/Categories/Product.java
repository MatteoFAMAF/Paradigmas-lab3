package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Product extends NamedEntity{

    private Boolean commercial;
    private String producer;

    public Product(String name, int frequency, List<String> topicList, Map<String, String> attributes){
        super(name, "Product", frequency, topicList, attributes);
        if (attributes != null) {
            if (attributes.get("Commercial") != null) {
                this.commercial = attributes.get("Commercial").equalsIgnoreCase("True");
            } else {
                this.commercial = null;     // necesario porque null.equalsIgnoreCase(x) no esta bueno hacerlo (asumo)
            }
            this.producer = attributes.get("Producer");  // get devuelve null si en el map no hay key "Producer"
        }
    };

    public Boolean getCommercial() {
        return commercial;
    }

    public String getProducer() {
        return producer;
    }

}
