@Service
public class FileService {

    private final String UPLOAD_DIR = "uploads/";

    public String upload(MultipartFile file) {
        try {
            Path path = Paths.get(UPLOAD_DIR + file.getOriginalFilename());
            Files.write(path, file.getBytes());
            return "File uploaded successfully: " + file.getOriginalFilename();
        } catch (IOException e) {
            throw new RuntimeException("Upload failed");
        }
    }

    public Resource download(String fileName) {
        try {
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Resource resource = new UrlResource(path.toUri());
            if (resource.exists()) {
                return resource;
            } else {
                throw new RuntimeException("File not found");
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("Download failed");
        }
    }

    public String delete(String fileName) {
        try {
            Files.deleteIfExists(Paths.get(UPLOAD_DIR + fileName));
            return "File deleted successfully: " + fileName;
        } catch (IOException e) {
            throw new RuntimeException("Delete failed");
        }
    }

    public String createFolder(String folderName) {
        try {
            Path folderPath = Paths.get(UPLOAD_DIR + folderName);
            if (!Files.exists(folderPath)) {
                Files.createDirectories(folderPath);
                return "Folder created successfully: " + folderName;
            } else {
                return "Folder already exists: " + folderName;
            }
        } catch (IOException e) {
            throw new RuntimeException("Folder creation failed");
        }
    }
}