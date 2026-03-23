package com.models;

import java.util.ArrayList;
import java.util.List;
 
public class RiesgoContext 
{
	private final EvaluacionRequest solicitud;
    private Riesgo currentRisk = Riesgo.BAJO;
    private final List<ReglaResult> results = new ArrayList<>();
    
    
    
    public RiesgoContext(EvaluacionRequest solicitud) {
        this.solicitud = solicitud;
    }

    public void addResult(ReglaResult result) {
        this.results.add(result);
    }

	public Riesgo getCurrentRisk() {
		return currentRisk;
	}

	public void setCurrentRisk(Riesgo currentRisk) {
		this.currentRisk = currentRisk;
	}

	public EvaluacionRequest getSolicitud() {
		return solicitud;
	}

	public List<ReglaResult> getResults() {
		return results;
	}
    
    
    

}
