package linger.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Reflection implements Serializable {
    private final String id, mixtapeId;
    private final String[] responses;
    private final LocalDateTime timestamp;
    public Reflection(String id,String mixtapeId,String[] responses){this.id=id;this.mixtapeId=mixtapeId;this.responses=responses.clone();this.timestamp=LocalDateTime.now();}
    public String getId(){return id;} public String getMixtapeId(){return mixtapeId;} public String[] getResponses(){return responses.clone();} public LocalDateTime getTimestamp(){return timestamp;}
}
