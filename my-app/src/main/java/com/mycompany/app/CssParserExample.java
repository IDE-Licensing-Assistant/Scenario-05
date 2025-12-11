
package com.mycompany.app;

import java.io.StringReader;

import org.w3c.css.sac.InputSource;
import org.w3c.dom.css.CSSRule;
import org.w3c.dom.css.CSSRuleList;
import org.w3c.dom.css.CSSStyleSheet;

import com.steadystate.css.parser.CSSOMParser;

public class CssParserExample {
    public static void main(String[] args) throws Exception {
        String css = 
            "body { background: #f0f0f0; color: #333; }\n" +
            ".highlight { font-weight: bold; color: red; }";

        // Use CSSOMParser (provided by CSS Parser)
        CSSOMParser parser = new CSSOMParser();
        InputSource source = new InputSource(new StringReader(css));
        CSSStyleSheet sheet = parser.parseStyleSheet(source, null, null);

        CSSRuleList rules = sheet.getCssRules();
        for (int i = 0; i < rules.getLength(); i++) {
            CSSRule rule = rules.item(i);
            System.out.println("Rule: " + rule.getCssText());
        }
    }
}
