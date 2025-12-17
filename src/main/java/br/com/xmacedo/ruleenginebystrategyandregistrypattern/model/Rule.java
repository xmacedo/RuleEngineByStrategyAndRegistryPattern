package br.com.xmacedo.ruleenginebystrategyandregistrypattern.model;

public interface Rule {
    String getName();
    boolean evaluate(Context context);
}
