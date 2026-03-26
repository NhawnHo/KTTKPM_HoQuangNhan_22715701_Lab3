package fit.se.adapter;

public class XmlSystem {

    public String readXml(String xmlData) {
        System.out.println("   [XmlSystem] Reading XML: " + xmlData);
        return xmlData;
    }

    public String buildXml(String tag, String value) {
        String xml = "<" + tag + ">" + value + "</" + tag + ">";
        System.out.println("   [XmlSystem] Built XML: " + xml);
        return xml;
    }

    public String buildXmlFromPairs(String[][] pairs) {
        StringBuilder sb = new StringBuilder("<data>");
        for (String[] pair : pairs) {
            sb.append("<").append(pair[0]).append(">")
              .append(pair[1])
              .append("</").append(pair[0]).append(">");
        }
        sb.append("</data>");
        String xml = sb.toString();
        System.out.println("   [XmlSystem] Built XML: " + xml);
        return xml;
    }
}
