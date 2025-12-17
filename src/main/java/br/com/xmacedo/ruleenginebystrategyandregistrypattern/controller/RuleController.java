package br.com.xmacedo.ruleenginebystrategyandregistrypattern.controller;

import br.com.xmacedo.ruleenginebystrategyandregistrypattern.model.Context;
import br.com.xmacedo.ruleenginebystrategyandregistrypattern.service.RuleEngine;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class RuleController {
    private final RuleEngine ruleEngine;

    public RuleController(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    @PostMapping("/evaluate")
    public ResponseEntity<Boolean> evaluateRule(@RequestParam String ruleName, @RequestBody Context context){
        return ResponseEntity.ok(ruleEngine.applyRule(ruleName, context));
    }
}
