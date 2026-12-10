package metamodel;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author leningzi
 */
public class Service {
    String id;
    List<Port> ports = new ArrayList<>();
    
    public Service(String id) {
        this.id = id;
    }
    
    public String getId(){
        return this.id;
    }
    
    public List<Port> getPorts() {
        return this.ports;
    }
    
    public void addPort(Port port){
        if (ports.size() < 2) { // no more than 2 ports
            ports.add(port);
        } else {
            throw new IllegalStateException("Maximum 2 ports allowed");
        }
    }
}