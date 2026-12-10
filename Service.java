package metamodel;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author leningzi
 */
public class Service {
    String id;
    List<InPort> inPorts = new ArrayList<>();
    List<OutPort> outPorts = new ArrayList<>();
    
    public Service(String id) {
        this.id = id;
    }
    
    public String getId(){
        return this.id;
    }
    
    public List<InPort> getInPorts() {
        return this.inPorts;
    }
    
    public void addInPort(InPort inP){
        this.inPorts.add(inP);
    }
    
    public List<OutPort> getOutPorts() {
        return this.outPorts;
    }
    
    public void addOutPort(OutPort outP){
        this.outPorts.add(outP);
    }
}