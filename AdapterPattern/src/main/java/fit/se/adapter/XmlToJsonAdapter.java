package fit.se.adapter;

/**
 * Adapter: chuyển đổi giữa XML và JSON.
 */
public class XmlToJsonAdapter implements DataConverter {
    private XmlSystem xmlSystem;

    public XmlToJsonAdapter(XmlSystem xmlSystem) {
        this.xmlSystem = xmlSystem;
    }

    /**
     * Client gửi XML → Adapter đọc qua XmlSystem → trả về JSON
     */
    @Override
    public String toJson(String xml) {
        System.out.println("   [Adapter] Converting XML → JSON");
        xmlSystem.readXml(xml);

        String result = xml.trim();
        // Handle <data>...</data> wrapper
        if (result.startsWith("<data>")) {
            result = result.replace("<data>", "").replace("</data>", "");
            String[] entries = result.split("(?<=</[^>]+>)(?=<)");
            StringBuilder json = new StringBuilder("{");
            for (int i = 0; i < entries.length; i++) {
                String tag = entries[i].replaceAll("<([^>]+)>.*", "$1");
                String val = entries[i].replaceAll("<[^>]+>([^<]*)</[^>]+>", "$1");
                json.append("\"").append(tag).append("\":\"").append(val).append("\"");
                if (i < entries.length - 1) json.append(",");
            }
            json.append("}");
            return json.toString();
        }

        // Single tag
        String tag = result.replaceAll("<([^>]+)>.*", "$1");
        String val = result.replaceAll("<[^>]+>([^<]*)</[^>]+>", "$1");
        return "{\"" + tag + "\":\"" + val + "\"}";
    }

    /**
     * Client gửi JSON → Adapter chuyển sang XML qua XmlSystem
     * Ví dụ: {"city":"Hanoi"}  →  <city>Hanoi</city>
     */
    @Override
    public String toXml(String json) {
        System.out.println("   [Adapter] Converting JSON → XML");

        // Simple parser: extract key-value pairs from {"k":"v",...}
        String content = json.trim()
                .replaceAll("^\\{", "").replaceAll("\\}$", "");
        String[] pairs = content.split(",(?=\\s*\")");

        if (pairs.length == 1) {
            String[] kv = pairs[0].replaceAll("\"", "").split(":");
            return xmlSystem.buildXml(kv[0].trim(), kv[1].trim());
        }

        String[][] kvPairs = new String[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            String[] kv = pairs[i].replaceAll("\"", "").split(":");
            kvPairs[i][0] = kv[0].trim();
            kvPairs[i][1] = kv[1].trim();
        }
        return xmlSystem.buildXmlFromPairs(kvPairs);
    }
}
