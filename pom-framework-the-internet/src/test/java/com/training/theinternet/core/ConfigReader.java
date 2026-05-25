package com.training.theinternet.core;

import java.io.InputStream;
import java.util.Properties;
public final classConfigReader{
private staticfinalPropertiesPROPERTIES=newProperties();
static{
try(InputStreaminputStream=ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){
if(inputStream==null){
thrownewRuntimeException("config.propertiesfileismissinginsidesrc/test/resources");
}
PROPERTIES.load(inputStream);
}catch(Exceptione){
thrownewRuntimeException("Unabletoloadconfig.properties",e);
}
}
privateConfigReader(){
}
publicstaticStringgetProperty(Stringkey){
Stringvalue=PROPERTIES.getProperty(key);
if(value==null||value.trim().isEmpty()){
thrownewRuntimeException("Missingkeyinconfig.properties:"+key);
}
returnvalue.trim();
}
publicstaticlonggetLongProperty(Stringkey){
try{
returnLong.parseLong(getProperty(key));
}catch(NumberFormatExceptionexception){
thrownewRuntimeException("Invalidnumericvalueinconfig.propertiesforkey:"+key,exception);
}
}
}
