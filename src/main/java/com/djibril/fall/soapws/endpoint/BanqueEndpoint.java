package com.djibril.fall.soapws.endpoint;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.soap.SoapHeaderElement;
import org.springframework.ws.soap.server.endpoint.annotation.SoapHeader;
import com.djibril.fall.entities.GetSoldeRequest;
@Endpoint
public class BanqueEndpoint {
//    @Autowired
//    private UserService userService;
    private static final String NAMESPACE_URI = "http://fall.com/ms2";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public GetSoldeRequest getSoldeRequest(
            @RequestPayload GetSoldeRequest request,
            @SoapHeader(value = "{http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd}Security") SoapHeaderElement soapHeaderElement
    ) {
        GetSoldeRequest response = new GetSoldeRequest();
        //response.setUser(userService.getUsers(request.getName()));
        return response;
    }
}
