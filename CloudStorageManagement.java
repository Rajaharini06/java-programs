
abstract class CloudFile {

    double storageSize;

    // Maximum permitted file size
    static final double MAX_FILE_SIZE = 1000;

    CloudFile(double storageSize) {
        this.storageSize = storageSize;
    }

    // Common file validation
    void validateFile() {
        if (storageSize > 0 && storageSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation: Successful");
        } else {
            System.out.println("File Validation: Failed");
        }
    }

    // Abstract method for storage cost
    abstract double calculateStorageCost();
}

// Image File
class ImageFile extends CloudFile {

    ImageFile(double size) {
        super(size);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 2;
    }
}

// Video File
class VideoFile extends CloudFile {

    VideoFile(double size) {
        super(size);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 5;
    }
}

// Document File
class DocumentFile extends CloudFile {

    DocumentFile(double size) {
        super(size);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 1;
    }
}

// Main Class
public class CloudStorageManagement {

    public static void main(String[] args) {

        CloudFile f1 = new ImageFile(100);
        CloudFile f2 = new VideoFile(200);
        CloudFile f3 = new DocumentFile(50);

        System.out.println("=== IMAGE FILE ===");
        f1.validateFile();
        System.out.println("Storage Size: " + f1.storageSize + " MB");
        System.out.println("Storage Cost: Rs." + f1.calculateStorageCost());

        System.out.println("\n=== VIDEO FILE ===");
        f2.validateFile();
        System.out.println("Storage Size: " + f2.storageSize + " MB");
        System.out.println("Storage Cost: Rs." + f2.calculateStorageCost());

        System.out.println("\n=== DOCUMENT FILE ===");
        f3.validateFile();
        System.out.println("Storage Size: " + f3.storageSize + " MB");
        System.out.println("Storage Cost: Rs." + f3.calculateStorageCost());
    }
}

