package com.example.soap.endpoint;

import com.example.soap.service.PolizzaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import com.example.soap.dto.*;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@Slf4j
public class PolizzaEndpoint {

    private static final String NAMESPACE_URI = "http://www.example.com/polizza";

    @Autowired
    private PolizzaService polizzaService;


    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreatePolizzaRequest")
    @ResponsePayload
    public CreatePolizzaResponse createOrder(@RequestPayload CreatePolizzaRequest request) {

        CreatePolizzaResponse response = new CreatePolizzaResponse();

        try {
            Polizza result = polizzaService.createPolizza(request.getIdTipoPolizza(),
                    request.getIdClasse(),
                    request.getCdIntestatario()
            );
            response.setPolizza(result);
            response.setSuccess(true);
            response.setMessage("Polizza creata");

        } catch (Exception e) {
            response.setSuccess(false);
            response.setMessage("Errore: " + e.getMessage());
        }

        return response;
    }

    /**
     * Operazione SOAP: Recupera un ordine per ID
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetPolizzaRequest")
    @ResponsePayload
    public GetPolizzaResponse getPolizza(@RequestPayload GetPolizzaRequest request) {

        GetPolizzaResponse response = new GetPolizzaResponse();

        try {
            Polizza result = polizzaService.getPolizzaById(request.getIdPolizza());

            response.setPolizza(result);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return response;
    }

    /**
     * Operazione SOAP: Recupera tutti gli ordini di un cliente
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllPolizzaRequest")
    @ResponsePayload
    public GetAllPolizzaResponse getAllPolizza(@RequestPayload GetAllPolizzaRequest request) {

        GetAllPolizzaResponse response = new GetAllPolizzaResponse();

        try {
            response.getPolizza().addAll(polizzaService.getAll());

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return response;
    }
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UpdatePolizzaRequest")
    @ResponsePayload
    public UpdatePolizzaResponse updatePolizza(@RequestPayload UpdatePolizzaRequest request) {
        UpdatePolizzaResponse response = new UpdatePolizzaResponse();
        try {
            response.setPolizza(polizzaService.updatePolizza(request.getPolizzaNuova()));
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeletePolizzaRequest")
    @ResponsePayload
    public DeletePolizzaResponse deletePolizza(@RequestPayload DeletePolizzaRequest request) {
        DeletePolizzaResponse response = new DeletePolizzaResponse();
        try {
            boolean result = polizzaService.deletePolizza(request.getIdPolizza());
            if (result) {
                response.setMessage("Polizza eliminata");
            } else {
                response.setMessage("Errore eliminazione polizza");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return response;
    }

}
