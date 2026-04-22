package aiproject.controller;

import org.fxmisc.richtext.InlineCssTextArea;

public class FormatController {
    public void formatAndDisplayAIResponse(InlineCssTextArea ai_area, String ai_response) {
        ai_area.clear();
        for (String ai_line : ai_response.split("\n")) {
            ai_line = ai_line.trim();
            if (ai_line.isEmpty()) {
                ai_area.appendText("\n");
                continue;
            }
            if (ai_line.endsWith(":") && !ai_line.contains("*")) {
                ai_area.appendText(ai_line + "\n");
                ai_area.setStyle(ai_area.getLength() -
                        ai_line.length() - 1, ai_area.getLength(),
                        "-fx-font-weight: bold; -fx-font-size: 14px;-fx-fill:rgb(255, 255, 255);");
                continue;
            }
            if (ai_line.startsWith("*")) {
                String clean = ai_line.replaceFirst("\\*+", "").trim();
                ai_area.appendText("• " + clean + "\n");
                ai_area.setStyle(ai_area.getLength() - clean.length() -2, ai_area.getLength(),
                        "-fx-fill:rgb(255, 255, 255); -fx-font-size: 14px;");
                continue;
            }
            ai_area.appendText(ai_line + "\n");
            ai_area.setStyle(ai_area.getLength() - ai_line.length()- 1, ai_area.getLength(),
                    "-fx-fill: rgb(255, 255, 255); -fx-font-size: 14px;");
        }
    }
}
