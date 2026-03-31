package com.models;

public interface RiesgoRule 
{
	void evaluate(RiesgoContext context);
	
	int getPrioridad();
    

}
