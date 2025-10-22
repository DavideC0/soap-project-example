package com.example.soap.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurer;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class SoapConfig implements WsConfigurer {

    /**
     * Registra il servlet SOAP principale che intercetta tutte le richieste
     * dirette a /ws/*
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);

        // tutte le chiamate SOAP passeranno da /ws/*
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    /**
     * Carica lo schema XSD da classpath (src/main/resources/xsd/orders.xsd)
     */
    @Bean
    public XsdSchema polizzaSchema() {
        return new SimpleXsdSchema(new ClassPathResource("xsd/polizza.xsd"));
    }

    /**
     * Genera automaticamente il WSDL basandosi sullo schema XSD.
     * Sarà disponibile all'indirizzo:
     *   http://localhost:8080/ws/orders.wsdl
     */
    @Bean(name = "polizza")
    public DefaultWsdl11Definition polizzaWsdl(XsdSchema polizzaSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("PolizzaPort");
        wsdl11Definition.setServiceName("PolizzaService");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://www.example.com/polizza");
        wsdl11Definition.setSchema(polizzaSchema);
        return wsdl11Definition;
    }

    // Esempio opzionale di come aggiungere un interceptor SOAP in futuro:
    // @Override
    // public void addInterceptors(List<EndpointInterceptor> interceptors) {
    //     interceptors.add(new PayloadLoggingInterceptor());
    // }
}

