package com.example.xmlsvc.controller;


import com.example.xmlsvc.service.XmlQueryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui")
public class UiController {

    private final XmlQueryService xmlQueryService;

    public UiController(XmlQueryService xmlQueryService) {
        this.xmlQueryService = xmlQueryService;
    }

    @GetMapping("/xpath")
    public String xpathForm(Model model,
                            @RequestParam(value = "sample", required = false) String sample) {
        String xml = """
                <person>
                  <id>123</id>
                  <name>Brandon Meneses</name>
                  <email>brandon@infinitum.pe</email>
                  <address>
                    <street>Av. Principal 123</street>
                    <city>Lima</city>
                    <country>PE</country>
                  </address>
                </person>
                """;
        model.addAttribute("xmlInput", sample != null ? xml : "");
        model.addAttribute("expr", sample != null ? "/person/address/city/text()" : "");
        model.addAttribute("result", null);
        model.addAttribute("error", null);
        return "xpath";
    }

    @PostMapping("/xpath")
    public String xpathSubmit(@RequestParam("xmlInput") String xmlInput,
                              @RequestParam("expr") String expr,
                              Model model) {
        String result = null;
        String error = null;
        try {
            result = xmlQueryService.evalXPath(xmlInput, expr);
        } catch (Exception ex) {
            error = ex.getClass().getSimpleName() + ": " + ex.getMessage();
        }
        model.addAttribute("xmlInput", xmlInput);
        model.addAttribute("expr", expr);
        model.addAttribute("result", result);
        model.addAttribute("error", error);
        return "xpath";
    }
}
