package bo.firmadigital.services.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Base64;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.firmadigital.firmar.Firmar;
import bo.firmadigital.firmar.FirmarPdf;
import bo.firmadigital.services.entities.Documento;
import bo.firmadigital.services.entities.DocumentoCSR;
import bo.firmadigital.services.entities.P12;
import bo.firmadigital.services.entities.Solicitud;
import bo.firmadigital.services.entities.SolicitudCSR;
import bo.firmadigital.token.Token;
import bo.firmadigital.token.TokenHsmCloud;

/**
 * @api {post} /firmar Firma un documento pdf.
 * @apiGroup Firmador
 * @apiVersion 1.0.0
 *
 * @apiHeader {String} [Content-Type=application/json] Tipo de contenido
 *
 * @apiParam {String} jwt Token de acceso generado por el usuario.
 * @apiParam {String} slot Slot del usuario en el HSM que contiene su clave privada (número de CI).
 * @apiParam {String} label Etiqueta asociada a la clave privada contenida en el HSM.
 * @apiParam {String} pin Clave de seguridad requerida para acceder al HSM.
 * @apiParam {Boolean} [bloquear] Bandera que en caso de estar presente con valor true, bloqueará la posibilidad de añadir más firmas al documento.
 * @apiParam {String} base64 Archivo pdf en base64 que se desea firmar.
 *
 * @apiParamExample {json} Request-Example:
 * {
 *     "jwt": "eyJ0eXAi...truncated...",
 *     "slot": "1234567",
 *     "label": "431831828236",
 *     "pin": "12345678",
 *     "base64": "MII...truncated...=="
 * }
 *
 * @apiSuccessExample {json} Success-Response:
 * {
 *     "base64": "MII...truncated...=="
 * }
 */
@RestController
@RequestMapping("/firmar")
public class FirmarController {
    @PostMapping()
    public Documento firmar(@RequestBody Solicitud solicitud) throws Exception {
        try {
            byte[] file = Base64.getDecoder().decode(solicitud.getBase64());
            Firmar firmar = FirmarPdf.getInstance(solicitud.getJWT(), solicitud.getSlot(), solicitud.getLabel(), solicitud.getPin());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            firmar.firmar(new ByteArrayInputStream(file), out, solicitud.isBloquear());
            Documento documento = new Documento();
            documento.setBase64(Base64.getEncoder().encodeToString(out.toByteArray()));
            return documento;
        } catch (IOException | GeneralSecurityException ex) {
            throw new Exception(ex.getMessage());
        }
    }

    /**
     * @api {post} /firmar/solicitud Firma una solicitud CSR en formato PEM.
     * @apiGroup Firmador
     * @apiVersion 1.0.0
     *
     * @apiHeader {String} [Content-Type=application/json] Tipo de contenido
     *
     * @apiParam {String} jwt Token de acceso generado por el usuario.
     * @apiParam {String} slot Slot del usuario en el HSM que contiene su clave privada (número de CI).
     * @apiParam {String} label Etiqueta asociada a la clave privada contenida en el HSM.
     * @apiParam {String} pin Clave de seguridad requerida para acceder al HSM.
     * @apiParam {String} payload Para la solicitud sería el CSR en formato PEM.
     *
     * @apiParamExample {json} Request-Example:
     * {
     *     "jwt": "eyJ0eXAi...truncated...",
     *     "slot": "1234567",
     *     "label": "431831828236",
     *     "pin": "12345678",
     *     "payload": "-----BEGIN CERTIFICATE REQUEST-----...truncated...-----END CERTIFICATE REQUEST-----"
     * }
     *
     * @apiSuccessExample {json} Success-Response:
     * {
     *     "jws": "eyJ4NXUiOiJ...truncated...3agg"
     * }
     */
    @PostMapping("/solicitud")
    public DocumentoCSR firmarSolicitud(@RequestBody SolicitudCSR solicitud) throws Exception {
        try {
            Token token = new TokenHsmCloud(solicitud.getJWT());
            token.iniciar(solicitud.getPin());
            DocumentoCSR documento = new DocumentoCSR();
            documento.setJws(token.jws(solicitud.getSlot(), solicitud.getLabel(), solicitud.getPayload()));
            token.salir();
            return documento;
        } catch (GeneralSecurityException ex) {
            throw new Exception(ex.getMessage());
        }
    }

    /**
     * @api {post} /firmar/p12 Firma un documento pdf por software.
     * @apiGroup Firmador
     * @apiVersion 1.0.0
     *
     * @apiHeader {String} [Content-Type=application/json] Tipo de contenido
     *
     * @apiParam {String} path Ruta en la que se buscará el para de claves p12.
     * @apiParam {String} label Etiqueta asociada a la clave privada contenida en el p12.
     * @apiParam {String} pin Clave de seguridad requerida para abrir el p12.
     * @apiParam {String} base64 Documento en formato base64.
     *
     * @apiParamExample {json} Request-Example:
     * {
     *     "path": "/home/usuario/Jacobitus/softoken.p12",
     *     "label": "431831828236",
     *     "pin": "12345678",
     *     "base64": "MII...truncated...=="
     * }
     *
     * @apiSuccessExample {json} Success-Response:
     * {
     *     "base64": "MII...truncated...=="
     * }
     */
    @PostMapping("/p12")
    public Documento firmarP12(@RequestBody P12 solicitud) throws Exception {
        try {
            byte[] file = Base64.getDecoder().decode(solicitud.getBase64());
            Firmar firmar = FirmarPdf.getInstance(solicitud.getPath(), solicitud.getLabel(), solicitud.getPin());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            firmar.firmar(new ByteArrayInputStream(file), out, solicitud.isBloquear());
            Documento documento = new Documento();
            documento.setBase64(Base64.getEncoder().encodeToString(out.toByteArray()));
            return documento;
        } catch (IOException | GeneralSecurityException ex) {
            throw new Exception(ex.getMessage());
        }
    }
}
