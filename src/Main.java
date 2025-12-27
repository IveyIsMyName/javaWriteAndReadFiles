
void main() {
    String fileName = "input.txt";

    try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        System.out.println("OK");
    } catch (IOException e) {
        System.out.println("Error: " + e.getMessage());
    }

    //--------------------------------------------------//
    String sourceFile = "source.txt";
    String resultFile = "result.txt";

    try (BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
         BufferedWriter writer = new BufferedWriter(new FileWriter(resultFile))) {
        String line;
        while ((line = reader.readLine()) != null){
            if (line.length() > 10){
                writer.write(line);
                writer.newLine();
            }
        }
        System.out.println("Файл успешно обработан");
    } catch (IOException e){
        System.out.println("Ошибка при работе с файлами: " + e.getMessage());
    }
}
