package com.engine.rules;

import org.springframework.stereotype.Component;

import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.VerificacionLegalProvider;

@Component
public class EmpresaNuevaRule implements RiesgoRule 
{ 
	
	private final VerificacionLegalProvider legalProvider;
	
	public EmpresaNuevaRule(VerificacionLegalProvider legalProvider) {
        this.legalProvider = legalProvider;
    }
	
	@Override
	public void evaluate(RiesgoContext context)
	{
		  
      Integer mesesExistiendo = legalProvider.mesesExisatencia( context.getSolicitud().empresaId() ); 
      
      if( mesesExistiendo != null &&  mesesExistiendo < 18 ) 
      { 
          context.setCurrentRisk(Riesgo.MEDIO);
          context.addResult(new ReglaResult("EmpresaNueva", true, "Menos de 18 meses activa"));
      }
 
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 1;
	}

	 
}
