package com.example.xmlsvc.controller;

import com.example.xmlsvc.model.Person;
import com.example.xmlsvc.service.XmlQueryService;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/xml")
public class XmlController {

    private final XmlQueryService xmlQueryService;

    public XmlController(XmlQueryService xmlQueryService) {
        this.xmlQueryService = xmlQueryService;
    }

    /**
     * Recibe un XML de Person, lo convierte a POJO y devuelve XML del mismo objeto (eco/transform).
     */
    @PostMapping(
            path = "/person",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public String createFromXmlDebug(@RequestBody Person person) throws Exception {
        Logger log = LoggerFactory.getLogger(XmlController.class);

        log.info("Objeto recibido (POJO): {}", person);

        XmlMapper xmlMapper = new XmlMapper();
        String xml = xmlMapper.writeValueAsString(person);
        log.info("POJO -> XML (manual): \n{}", xml);

        return xml;
    }

    /**
     * Consulta un valor dentro de un XML arbitrario usando XPath.
     * Ej: /xml/query?expr=/root/user/@id
     */
    @PostMapping(
            path = "/query",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    public String queryXml(@RequestBody String rawXml,
                           @RequestParam(name = "expr") String xpathExpr) throws Exception {
        return xmlQueryService.evalXPath(rawXml, xpathExpr);
    }
}