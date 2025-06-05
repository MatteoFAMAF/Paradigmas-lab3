package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Event extends NamedEntity{
    
    private String canon;
    private String date;
    private Boolean recurrent;

    public Event(String name, int frequency, List<String> topicList, Map<String, String> attributes){
        super(name, "Event", frequency, topicList, attributes);
        if (attributes != null) {
            this.canon = attributes.get("Canon");
            this.date = attributes.get("Date");
            if (attributes.get("Recurrent") != null) {
                this.recurrent = attributes.get("Recurrent").equalsIgnoreCase("True");
            } else {
                this.recurrent = null;     // necesario porque null.equalsIgnoreCase(x) no esta bueno hacerlo (asumo)
            }
        }
    };

    public String getCanon() {
        return canon;
    }

    public String getDate() {
        return date;
    }

    public Boolean getRecurrent() {
        return recurrent;
    }
}
