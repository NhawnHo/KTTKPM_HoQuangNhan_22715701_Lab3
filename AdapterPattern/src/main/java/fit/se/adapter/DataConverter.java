package fit.se.adapter;

public interface DataConverter {
    String toJson(String xml);
    String toXml(String json);
}
