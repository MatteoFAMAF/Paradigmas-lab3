package namedEntity.Categories;

import java.util.List;
import java.util.Map;

import namedEntity.NamedEntity;

public class Organization extends NamedEntity{

    private String canon;
    private Integer memberQuantity;
    private String orgType;

    public Organization(String name, int frequency, List<String> topicList, Map<String, String> attributes){
        super(name, "Organization", frequency, topicList, attributes);
        if (attributes != null) {
            this.canon = attributes.get("Canon");
            if (attributes.get("MemberQuantity") != null) {
                this.memberQuantity = Integer.parseInt(attributes.get("MemberQuantity"));
            } else {
                this.memberQuantity = null;
            }
            this.orgType = attributes.get("OrgType");
        }
    };

    public String getCanon() {
        return canon;
    }

    public Integer getMemberQuantity() {
        return memberQuantity;
    }

    public String getOrgType() {
        return orgType;
    }
}
