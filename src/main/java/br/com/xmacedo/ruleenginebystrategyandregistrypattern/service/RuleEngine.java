package br.com.xmacedo.ruleenginebystrategyandregistrypattern.service;

import br.com.xmacedo.ruleenginebystrategyandregistrypattern.model.Context;
import br.com.xmacedo.ruleenginebystrategyandregistrypattern.model.Rule;
import org.springframework.stereotype.Service;

@Service
public class RuleEngine {
    private final RuleRegistry ruleRegistry;

    public RuleEngine(RuleRegistry ruleRegistry) {
        this.ruleRegistry = ruleRegistry;
    }

    public boolean applyRule(String ruleName, Context context) {
        Rule rule = ruleRegistry.getRule(ruleName);
        if (null == rule) {
            throw new IllegalArgumentException("Unknown rule: " + ruleName);
        }
        return rule.evaluate(context);
    }
}
