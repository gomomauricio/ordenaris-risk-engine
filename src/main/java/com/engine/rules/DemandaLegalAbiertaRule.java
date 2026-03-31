package com.engine.rules;

import org.springframework.stereotype.Component;

import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.VerificacionLegalProvider;

@Component
public class DemandaLegalAbiertaRule implements RiesgoRule 
{ 
	
	private final VerificacionLegalProvider legalProvider;
	
	public DemandaLegalAbiertaRule(VerificacionLegalProvider legalProvider) {
        this.legalProvider = legalProvider;
    }
	
	@Override
	public void evaluate(RiesgoContext context)
	{
		 
      if( legalProvider.isProcesosJudiciales( context.getSolicitud().empresaId() ) ) 
      { 
          context.setCurrentRisk(Riesgo.ALTO);
          context.addResult(new ReglaResult("DemandaLegal", true, "Existe almenos un juicio mercantil"));
      }
 
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 6;
	}

	 
}
