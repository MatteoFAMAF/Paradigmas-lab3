package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Other extends NamedEntity{

    private String comments;

    public Other(String name, int frequency, List<String> topicList, Map<String, String> attributes){
        super(name, "Other", frequency, topicList, attributes);
        if (attributes != null) {
            this.comments = attributes.get("Comments");
        }
    };

    public String getComments() {
        return comments;
    }

}
