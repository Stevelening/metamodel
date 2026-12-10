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
    
    public void addInPort(InPort inP){
        this.inPorts.add(inP);
    }
    
    public void addOutPort(OutPort outP){
        this.outPorts.add(outP);
    }
}