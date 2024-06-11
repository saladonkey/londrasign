define({ "api": [
  {
    "type": "post",
    "url": "/firmar",
    "title": "Firma un documento pdf.",
    "group": "Firmador",
    "version": "1.0.0",
    "header": {
      "fields": {
        "Header": [
          {
            "group": "Header",
            "type": "String",
            "optional": true,
            "field": "Content-Type",
            "defaultValue": "application/json",
            "description": "<p>Tipo de contenido</p>"
          }
        ]
      }
    },
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "jwt",
            "description": "<p>Token de acceso generado por el usuario.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "slot",
            "description": "<p>Slot del usuario en el HSM que contiene su clave privada (número de CI).</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "label",
            "description": "<p>Etiqueta asociada a la clave privada contenida en el HSM.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "pin",
            "description": "<p>Clave de seguridad requerida para acceder al HSM.</p>"
          },
          {
            "group": "Parameter",
            "type": "Boolean",
            "optional": true,
            "field": "bloquear",
            "description": "<p>Bandera que en caso de estar presente con valor true, bloqueará la posibilidad de añadir más firmas al documento.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "base64",
            "description": "<p>Archivo pdf en base64 que se desea firmar.</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "Request-Example:",
          "content": "{\n    \"jwt\": \"eyJ0eXAi...truncated...\",\n    \"slot\": \"1234567\",\n    \"label\": \"431831828236\",\n    \"pin\": \"12345678\",\n    \"base64\": \"MII...truncated...==\"\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "examples": [
        {
          "title": "Success-Response:",
          "content": "{\n    \"base64\": \"MII...truncated...==\"\n}",
          "type": "json"
        }
      ]
    },
    "filename": "/home/alberto/NetBeansProjects/services/src/main/java/bo/firmadigital/services/controllers/FirmarController.java",
    "groupTitle": "Firmador",
    "name": "PostFirmar",
    "sampleRequest": [
      {
        "url": "http://localhost:8080/firmar"
      }
    ]
  },
  {
    "type": "post",
    "url": "/firmar/p12",
    "title": "Firma un documento pdf por software.",
    "group": "Firmador",
    "version": "1.0.0",
    "header": {
      "fields": {
        "Header": [
          {
            "group": "Header",
            "type": "String",
            "optional": true,
            "field": "Content-Type",
            "defaultValue": "application/json",
            "description": "<p>Tipo de contenido</p>"
          }
        ]
      }
    },
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "path",
            "description": "<p>Ruta en la que se buscará el para de claves p12.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "label",
            "description": "<p>Etiqueta asociada a la clave privada contenida en el p12.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "pin",
            "description": "<p>Clave de seguridad requerida para abrir el p12.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "base64",
            "description": "<p>Documento en formato base64.</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "Request-Example:",
          "content": "{\n    \"path\": \"/home/usuario/Jacobitus/softoken.p12\",\n    \"label\": \"431831828236\",\n    \"pin\": \"12345678\",\n    \"base64\": \"MII...truncated...==\"\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "examples": [
        {
          "title": "Success-Response:",
          "content": "{\n    \"base64\": \"MII...truncated...==\"\n}",
          "type": "json"
        }
      ]
    },
    "filename": "/home/alberto/Documentos/services/src/main/java/bo/firmadigital/services/controllers/FirmarController.java",
    "groupTitle": "Firmador",
    "name": "PostFirmarP12",
    "sampleRequest": [
      {
        "url": "http://localhost:8080/firmar/p12"
      }
    ]
  },
  {
    "type": "post",
    "url": "/firmar/solicitud",
    "title": "Firma una solicitud CSR en formato PEM.",
    "group": "Firmador",
    "version": "1.0.0",
    "header": {
      "fields": {
        "Header": [
          {
            "group": "Header",
            "type": "String",
            "optional": true,
            "field": "Content-Type",
            "defaultValue": "application/json",
            "description": "<p>Tipo de contenido</p>"
          }
        ]
      }
    },
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "jwt",
            "description": "<p>Token de acceso generado por el usuario.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "slot",
            "description": "<p>Slot del usuario en el HSM que contiene su clave privada (número de CI).</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "label",
            "description": "<p>Etiqueta asociada a la clave privada contenida en el HSM.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "pin",
            "description": "<p>Clave de seguridad requerida para acceder al HSM.</p>"
          },
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "payload",
            "description": "<p>Para la solicitud sería el CSR en formato PEM.</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "Request-Example:",
          "content": "{\n    \"jwt\": \"eyJ0eXAi...truncated...\",\n    \"slot\": \"1234567\",\n    \"label\": \"431831828236\",\n    \"pin\": \"12345678\",\n    \"payload\": \"-----BEGIN CERTIFICATE REQUEST-----...truncated...-----END CERTIFICATE REQUEST-----\"\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "examples": [
        {
          "title": "Success-Response:",
          "content": "{\n    \"jws\": \"eyJ4NXUiOiJ...truncated...3agg\"\n}",
          "type": "json"
        }
      ]
    },
    "filename": "/home/alberto/NetBeansProjects/services/src/main/java/bo/firmadigital/services/controllers/FirmarController.java",
    "groupTitle": "Firmador",
    "name": "PostFirmarSolicitud",
    "sampleRequest": [
      {
        "url": "http://localhost:8080/firmar/solicitud"
      }
    ]
  },
  {
    "type": "post",
    "url": "/validar",
    "title": "Valida la firma de un documento pdf.",
    "group": "Validador",
    "version": "1.0.0",
    "header": {
      "fields": {
        "Header": [
          {
            "group": "Header",
            "type": "String",
            "optional": true,
            "field": "Content-Type",
            "defaultValue": "application/json",
            "description": "<p>Tipo de contenido</p>"
          }
        ]
      }
    },
    "parameter": {
      "fields": {
        "Parameter": [
          {
            "group": "Parameter",
            "type": "String",
            "optional": false,
            "field": "base64",
            "description": "<p>Archivo pdf en base64 que se desea firmar.</p>"
          }
        ]
      },
      "examples": [
        {
          "title": "Request-Example:",
          "content": "{\n    \"base64\": \"MII...truncated...==\"\n}",
          "type": "json"
        }
      ]
    },
    "success": {
      "examples": [
        {
          "title": "Success-Response:",
          "content": "[\n    {\n        \"noModificado\": true,\n        \"cadenaConfianza\": false,\n        \"firmadoDuranteVigencia\": true,\n        \"firmadoAntesRevocacion\": false,\n        \"versionado\": false,\n        \"timeStamp\": null,\n        \"fechaFirma\": \"2022-05-23T18:48:37.000+00:00\",\n        \"certificado\": {\n            \"ci\": \"5500416-\",\n            \"nombreSignatario\": \"ALBERTO DANIEL INCH SAINZ\",\n            \"cargoSignatario\": \"Jefe de la UID\",\n            \"organizacionSignatario\": \"ADSIB\",\n            \"emailSignatario\": \"ainch@adsib.gob.bo\",\n            \"nombreECA\": \"Entidad Certificadora Publica ADSIB\",\n            \"descripcionECA\": \"Persona Juridica Firma Simple\",\n            \"inicioValidez\": \"2022-05-18T16:14:35.000-04:00\",\n            \"finValidez\": \"2022-06-17T20:00:00.000-04:00\",\n            \"revocado\": null\n        }\n    }\n]",
          "type": "json"
        }
      ]
    },
    "filename": "/home/alberto/NetBeansProjects/services/src/main/java/bo/firmadigital/services/controllers/ValidarController.java",
    "groupTitle": "Validador",
    "name": "PostValidar",
    "sampleRequest": [
      {
        "url": "http://localhost:8080/validar"
      }
    ]
  }
] });
