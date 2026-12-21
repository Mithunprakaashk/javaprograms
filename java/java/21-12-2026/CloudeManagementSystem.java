
abstract class CloudFile {
    private String fileName;
    private double fileSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    boolean validateFile() {
        return fileSize > 0 && fileSize <= MAX_FILE_SIZE;
    }

    double getFileSize() {
        return fileSize;
    }

    String getFileName() {
        return fileName;
    }

    abstract double calculateStorageCost();

    void displayDetails() {
        if (validateFile()) {
            System.out.println("File Name: " + fileName);
            System.out.println("File Size: " + fileSize + " MB");
            System.out.println("Storage Cost: " + calculateStorageCost());
        } else {
            System.out.println("Invalid file size!");
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return getFileSize() * 0.5;
    }
}

class VideoFile extends CloudFile {
    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return getFileSize() * 2.0;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateStorageCost() {
        return getFileSize() * 0.2;
    }
}

public class CloudeManagementSystem {
    public static void main(String[] args) {

        CloudFile f1 = new ImageFile("Photo.jpg", 100);
        CloudFile f2 = new VideoFile("Movie.mp4", 500);
        CloudFile f3 = new DocumentFile("Report.pdf", 50);

        System.out.println("===== IMAGE FILE =====");
        f1.displayDetails();

        System.out.println("\n===== VIDEO FILE =====");
        f2.displayDetails();

        System.out.println("\n===== DOCUMENT FILE =====");
        f3.displayDetails();
    }
}

