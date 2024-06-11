package bo.firmadigital.services.controllers;

import java.io.ByteArrayInputStream;
import java.util.Base64;
import java.util.LinkedList;
import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.firmadigital.services.entities.Certificado;
import bo.firmadigital.services.entities.Documento;
import bo.firmadigital.services.entities.Firma;
import bo.firmadigital.validar.CertDate;
import bo.firmadigital.validar.Validar;
import bo.firmadigital.validar.ValidarPdf;

/**
 * @api {post} /validar Valida la firma de un documento pdf.
 * @apiGroup Validador
 * @apiVersion 1.0.0
 *
 * @apiHeader {String} [Content-Type=application/json] Tipo de contenido
 *
 * @apiParam {String} base64 Archivo pdf en base64 que se desea firmar.
 *
 * @apiParamExample {json} Request-Example:
 * {
 *     "base64": "MII...truncated...=="
 * }
 *
 * @apiSuccessExample {json} Success-Response:
 * [
 *     {
 *         "noModificado": true,
 *         "cadenaConfianza": false,
 *         "firmadoDuranteVigencia": true,
 *         "firmadoAntesRevocacion": false,
 *         "versionado": false,
 *         "timeStamp": null,
 *         "fechaFirma": "2022-05-23T18:48:37.000+00:00",
 *         "certificado": {
 *             "ci": "5500416-",
 *             "nombreSignatario": "ALBERTO DANIEL INCH SAINZ",
 *             "cargoSignatario": "Jefe de la UID",
 *             "organizacionSignatario": "ADSIB",
 *             "emailSignatario": "ainch@adsib.gob.bo",
 *             "nombreECA": "Entidad Certificadora Publica ADSIB",
 *             "descripcionECA": "Persona Juridica Firma Simple",
 *             "inicioValidez": "2022-05-18T16:14:35.000-04:00",
 *             "finValidez": "2022-06-17T20:00:00.000-04:00",
 *             "revocado": null
 *         }
 *     }
 * ]
 */
@RestController
@RequestMapping("/validar")
public class ValidarController {
    @PostMapping()
    public List<Firma> validar(@RequestBody Documento documento) {
        byte[] file = Base64.getDecoder().decode(documento.getBase64());
        Validar validar = new ValidarPdf(new ByteArrayInputStream(file));
        List<Firma> firmas = new LinkedList<>();
        for (CertDate cert : validar) {
            Firma firma = new Firma(cert.isValid(), cert.isPKI(), cert.isActive(), cert.isOCSP(), cert.isValidAlerted());
            firma.setTimeStamp(cert.getTimeStamp());
            firma.setFechaFirma(cert.getSignDate());
            firma.setCertificado(new Certificado(cert));
            firmas.add(firma);
        }
        return firmas;
    }
}
