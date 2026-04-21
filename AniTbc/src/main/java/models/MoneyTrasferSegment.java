package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MoneyTrasferSegment {
       @JsonProperty("mtSystem")
       private String mtSystem;

       @JsonProperty("name")
       private String name;

       @JsonProperty("imageUrl")
       private String imageUrl;

       @JsonProperty("currencies")
       private String[] currencies;
}
