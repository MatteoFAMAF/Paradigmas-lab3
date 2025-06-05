package namedEntity.Categories;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import namedEntity.NamedEntity;

public class Date extends NamedEntity{

    private String canon;
    private java.util.Date precise;

    public Date(String name, int frequency, List<String> topicList, Map<String, String> attributes){
        super(name, "Date", frequency, topicList, attributes);
        if (attributes != null) {
            this.canon = attributes.get("Canon");
            if (attributes.get("Precise") != null) {
                // el map tiene la fecha como string, asi que necesito formatearla y obtener un obj de tipo Date (de java.util)
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd H:m:s", Locale.ENGLISH);
                try {
                    this.precise = formatter.parse(attributes.get("Precise"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                this.precise = null;
            }
        }
    };

    public String getCanon() {
        return canon;
    }

    public java.util.Date getPrecise() {
        return precise;
    }
}
