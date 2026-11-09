package dev.joguenco.client.sri;

import dev.joguenco.util.FileLocalUtils;
import dev.joguenco.util.SendWebServices;
import java.io.File;
import java.io.IOException;
import recepcion.ws.sri.gob.ec.RespuestaSolicitud;

public class Send {

    public static RespuestaSolicitud execute(final String wsdlLocation, final String fileName)
            throws IOException {
        RespuestaSolicitud response = new RespuestaSolicitud();
        File file = new File(fileName);

        byte[] fileByte = FileLocalUtils.fileToByte(file);
        response = SendWebServices.getResponse(wsdlLocation, file);

        FileLocalUtils.validateResponseSend(response, fileByte, file.getName(), "/tmp", "/tmp");

        return response;
    }
}
