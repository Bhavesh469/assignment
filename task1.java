// CloudHostingProvider.java
interface CloudHostingProvider {
    void createServer(String region);
    void listServers(String region);
}

// CDNProvider.java
interface CDNProvider {
    String getCDNAddress();
}

// CloudStorageProvider.java
interface CloudStorageProvider {
    void storeFile(String name);
    String getFile(String name);
}

// Amazon.java
class Amazon implements CloudHostingProvider, CDNProvider {

    @Override
    public void createServer(String region) {
        System.out.println("Amazon created server in: " + region);
    }

    @Override
    public void listServers(String region) {
        System.out.println("Listing Amazon servers in: " + region);
    }

    @Override
    public String getCDNAddress() {
        return "cdn.amazoncloud.com";
    }
}

// Dropbox.java
class Dropbox implements CloudStorageProvider {

    @Override
    public void storeFile(String name) {
        System.out.println("File stored in Dropbox: " + name);
    }

    @Override
    public String getFile(String name) {
        return "Retrieving file from Dropbox: " + name;
    }
}

// MainFig1.java
public class task1 {
    public static void main(String[] args) {
        Amazon amazon = new Amazon();
        amazon.createServer("Asia");
        amazon.listServers("pakistan");
        System.out.println("CDN: " + amazon.getCDNAddress());

        Dropbox dropbox = new Dropbox();
        dropbox.storeFile("project.zip");
        System.out.println(dropbox.getFile("project.zip"));
    }
}
