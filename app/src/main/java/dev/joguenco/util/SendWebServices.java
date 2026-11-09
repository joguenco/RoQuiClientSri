package dev.joguenco.util;

import jakarta.xml.ws.WebServiceException;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;
import recepcion.ws.sri.gob.ec.*;

public class SendWebServices {

    private static RecepcionComprobantesOfflineService service;

    public SendWebServices(String wsdlLocation) throws MalformedURLException, WebServiceException {
        try {
            URL url = new URL(wsdlLocation);
            QName qname =
                    new QName(
                            "http://ec.gob.sri.ws.recepcion",
                            "RecepcionComprobantesOfflineService");
            service = new RecepcionComprobantesOfflineService(url, qname);
        } catch (WebServiceException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public RespuestaSolicitud send(File xmlFile) {
        RespuestaSolicitud response = null;
        try {
            RecepcionComprobantesOffline port = service.getRecepcionComprobantesOfflinePort();
            response = port.validarComprobante(FileLocalUtils.fileToByte(xmlFile));
        } catch (IOException | WebServiceException e) {
            System.out.println(e.getMessage());
            response = new RespuestaSolicitud();
            response.setEstado(e.getMessage());
            return response;
        }
        return response;
    }

    public static RespuestaSolicitud getResponse(final String wsdlLocation, File file) {
        RespuestaSolicitud response = new RespuestaSolicitud();
        SendWebServices clientWebService = null;
        try {
            clientWebService = new SendWebServices(wsdlLocation);
        } catch (MalformedURLException | WebServiceException ex) {
            System.out.println(ex.getMessage());
            response.setEstado(ex.getMessage());
            return response;
        }
        response = clientWebService.send(file);

        return response;
    }
}
