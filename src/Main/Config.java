package Main;

import java.io.*;

public class Config {
    Board board;

    public Config(Board board) {
        this.board = board;
    }

    public void saveConfig() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("src/rsc/Config.txt"));

            //Music
            bw.write(String.valueOf(board.music.volumeScale));
            bw.newLine();

            //SE
            bw.write(String.valueOf(board.soundE.volumeScale));
            bw.newLine();

            bw.close();
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public void loadConfig() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("src/rsc/Config.txt"));
            String s;

            //Music
            s = br.readLine();
            board.music.volumeScale = Integer.parseInt(s);

            //SE
            s = br.readLine();
            board.soundE.volumeScale = Integer.parseInt(s);

            br.close();
        } catch(FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
