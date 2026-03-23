package com.engine;

 
import java.util.List;

import org.springframework.stereotype.Service;

import com.models.EvaluacionRequest;
import com.models.EvaluacionResponse; 
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;

import lombok.Data;

@Service
@Data
public class OrdenarisRiskEngine 
{
	

    private final List<RiesgoRule> reglas;
 

    public EvaluacionResponse evaluate(EvaluacionRequest request) 
    {
        RiesgoContext context = new RiesgoContext(request);
        
        for (RiesgoRule rule : reglas) {
            rule.evaluate(context);
            
            //  RECHAZADO terminar por prioridad
            if (context.getCurrentRisk() == Riesgo.RECHAZADO) break;
        }

        return new EvaluacionResponse(
            context.getCurrentRisk(),
            context.getResults(),
            "Evaluación completada basada en " + context.getResults().size() + " reglas."
        );
    }

}
