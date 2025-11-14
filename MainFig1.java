public class MainFig1 {

    public static void main(String[] args) {

        // Amazon cloud operations
        Amazon amazonCloud = new Amazon();
        amazonCloud.launchServer("Asia-Pacific");
        amazonCloud.showServers("Singapore");
        System.out.println("CDN Link: " + amazonCloud.fetchCDNLink());

        System.out.println("-------------------------------------------");

        // Dropbox cloud storage operations
        Dropbox dropboxStorage = new Dropbox();
        dropboxStorage.uploadFile("userdata_backup.zip");
        System.out.println(dropboxStorage.downloadFile("userdata_backup.zip"));
    }
}

/* ---------------------- INTERFACES ---------------------- */

interface CloudHostingProvider {
    void launchServer(String region);
    void showServers(String region);
}

interface CDNProvider {
    String fetchCDNLink();
}

interface CloudStorageProvider {
    void uploadFile(String fileName);
    String downloadFile(String fileName);
}

/* ---------------------- IMPLEMENTING CLASSES ---------------------- */

class Amazon implements CloudHostingProvider, CDNProvider {

    @Override
    public void launchServer(String region) {
        System.out.println("Amazon Cloud: Server launched in region -> " + region);
    }

    @Override
    public void showServers(String region) {
        System.out.println("Amazon Cloud: Listing active servers in -> " + region);
    }

    @Override
    public String fetchCDNLink() {
        return "https://cdn.amazoncloud.global/";
    }
}

class Dropbox implements CloudStorageProvider {

    @Override
    public void uploadFile(String fileName) {
        System.out.println("Dropbox Storage: Successfully uploaded -> " + fileName);
    }

    @Override
    public String downloadFile(String fileName) {
        return "Dropbox Storage: Downloading file -> " + fileName;
    }
}
