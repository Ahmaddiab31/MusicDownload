import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
// Пример использования

        String fileURL ="https://avatars.mds.yandex.net/i?id=af7a022231efaf3cd4219fef86be3ed9_l-4821391-images-thumbs&n=13"+".png";
        String saveDir = "download";
// Поток 1: скачивание
        Thread downloadThread = new Thread(() -> {
            try {
                createDirectoryIfNotExists(saveDir);
                downloadFileNIO(fileURL, saveDir);
            } catch (IOException e) {
                System.err.println("Ошибка при загрузке файла: " + e.getMessage());
            }
        });

// Поток 2: проигрывание музыки
        Thread musicThread = new Thread(() -> {
            try {
// Подождать немного, чтобы файл успел начать скачиваться
                Thread.sleep(3000);

// Путь к плееру и песне
                String song = "C:\\Users\\ahmad\\OneDrive\\Desktop\\aHR0cDovL2YubXAzcG9pc2submV0L21wMy8wMDkvNDkzLzkzMi85NDkzOTMyLm1wMw==.mp3"; // имя файла
                String player = "C:\\Program Files (x86)\\Windows Media Player\\wmplayer.exe";

                ProcessBuilder pb = new ProcessBuilder(player, song);
                pb.start();

                System.out.println(" Музыка запущена!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

// Запускаем оба потока
        downloadThread.start();
        musicThread.start();
    }



    public static void downloadFileNIO(String fileURL, String saveDir) throws IOException {
// Создаем объект URL из строки
        URL url = new URL(fileURL);

// Извлекаем имя файла из URL
        String fileName = getFileNameFromURL(url);

// Создаем полный путь для сохранения файла
        String filePath = saveDir + File.separator + fileName;

        System.out.println("Загрузка файла: " + fileName);
        System.out.println("Сохраняем в: " + filePath);

// Загружаем файл с использованием Files.copy
        try (InputStream in = url.openStream()) {
            Files.copy(in, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
        }

        System.out.println("Файл успешно загружен!");

        /*try{

            String song ="C:\\Users\\ahmad\\OneDrive\\Desktop\\"+fileName ;
            String player ="C:\\Program Files (x86)\\Windows Media Player\\wmplayer.exe";
            ProcessBuilder pb = new ProcessBuilder(player,song);
            pb.start();
        }catch (IOException e){

        }*/
    }


    public static void downloadFileIO(String fileURL, String saveDir) throws IOException {
        URL url = new URL(fileURL);
        String fileName = getFileNameFromURL(url);
        String filePath = saveDir + File.separator + fileName;

        System.out.println("Загрузка файла (IO метод): " + fileName);

// Открываем соединение с URL
        try (InputStream in = url.openStream();
             FileOutputStream out = new FileOutputStream(filePath)) {

            byte[] buffer = new byte[4096];
            int bytesRead;

// Читаем данные порциями и записываем в файл
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }

        System.out.println("Файл успешно загружен!");
    }


    private static String getFileNameFromURL(URL url) {
        String path = url.getPath();
        return path.substring(path.lastIndexOf('/') + 1);
    }

    
    private static void createDirectoryIfNotExists(String dirPath) {
        File directory = new File(dirPath);
        if (!directory.exists()) {
            directory.mkdirs();
            System.out.println("Создана директория: " + dirPath);
        }
    }

}