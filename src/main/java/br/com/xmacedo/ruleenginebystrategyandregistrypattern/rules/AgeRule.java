package br.com.xmacedo.ruleenginebystrategyandregistrypattern.rules;

import br.com.xmacedo.ruleenginebystrategyandregistrypattern.model.Context;
import br.com.xmacedo.ruleenginebystrategyandregistrypattern.model.Rule;
import org.springframework.stereotype.Component;

@Component
public class AgeRule implements Rule {

    @Override
    public String getName() {
        return "AGE_RULE";
    }

    @Override
    public boolean evaluate(Context context) {
        return context.getAge() > 60;
    }
}
