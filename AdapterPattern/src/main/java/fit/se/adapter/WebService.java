package fit.se.adapter;

/**
 * Client: WebService chỉ làm việc với JSON.
 * Không biết gì về XmlSystem — chỉ gọi qua DataConverter.
 */
public class WebService {
    private String serviceName;
    private DataConverter converter;

    public WebService(String serviceName, DataConverter converter) {
        this.serviceName = serviceName;
        this.converter = converter;
    }

    /** Nhận dữ liệu XML từ bên ngoài, chuyển sang JSON để xử lý */
    public String receiveXml(String xml) {
        System.out.println("[" + serviceName + "] Received XML, converting to JSON...");
        String json = converter.toJson(xml);
        System.out.println("[" + serviceName + "] Using JSON: " + json);
        return json;
    }

    /** Gửi dữ liệu JSON sang hệ thống XML */
    public String sendJson(String json) {
        System.out.println("[" + serviceName + "] Sending JSON, converting to XML...");
        String xml = converter.toXml(json);
        System.out.println("[" + serviceName + "] XML sent: " + xml);
        return xml;
    }
}
