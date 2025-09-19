package Classes;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Arquivo {

    private String nomearquivo;
    private RandomAccessFile arquivo;
    private int comparacoes, movimentacoes;
    private static final String TEMP_DIR = "./temp/";
    private static final int NUM_REGISTROS = 1024;

    public Arquivo(String nomearquivo) {
        this.nomearquivo = nomearquivo;

        File tempDir = new File(TEMP_DIR);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        try {
            arquivo = new RandomAccessFile(nomearquivo, "rw");
        } catch (IOException e) {
            System.err.println("Erro ao abrir o arquivo " + nomearquivo + ": " + e.getMessage());
        }
        comparacoes = 0;
        movimentacoes = 0;
    }


    public int getComparacoes() {
        return comparacoes;
    }

    public int getMovimentacoes() {
        return movimentacoes;
    }

    public RandomAccessFile getArquivo() {
        return arquivo;
    }

    public void truncate(long pos) {
        try {
            arquivo.setLength(pos * Registro.length());
        } catch (IOException exc) {
            System.err.println("Erro ao truncar o arquivo: " + exc.getMessage());
        }
    }

    public boolean eof() {
        try {
            return arquivo.getFilePointer() == arquivo.length();
        } catch (IOException e) {
            System.err.println("Erro ao verificar EOF: " + e.getMessage());
            return false;
        }
    }

    public void inserirRegNoFinal(Registro reg) {
        seekArq(filesize());
        reg.gravaNoArq(arquivo);
    }

    public int filesize() {
        try {
            return (int) arquivo.length() / Registro.length();
        } catch (Exception e) {
            System.err.println("Erro ao obter tamanho do arquivo: " + e.getMessage());
            return 0;
        }
    }

    public void seekArq(int pos) {
        try {
            arquivo.seek(pos * Registro.length());
        } catch (IOException e) {
            System.err.println("Erro ao posicionar o arquivo: " + e.getMessage());
        }
    }

    public void fechar() {
        try {
            arquivo.close();
        } catch (IOException e) {
            System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
        }
    }

}
