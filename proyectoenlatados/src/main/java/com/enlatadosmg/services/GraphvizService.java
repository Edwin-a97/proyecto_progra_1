package com.enlatadosmg.services;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

public class GraphvizService {

    // ⚠️ CAMBIA ESTA RUTA SI TU DOT.EXE ESTÁ EN OTRA CARPETA
    private static final String DOT_PATH = "C:\\Program Files\\Graphviz\\bin\\dot.exe";

    public byte[] generarImagenDesdeDot(String dot, String nombreArchivo) throws IOException, InterruptedException {
        File carpeta = new File("reportes");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        File dotFile = new File(carpeta, nombreArchivo + ".dot");
        File pngFile = new File(carpeta, nombreArchivo + ".png");

        try (FileWriter writer = new FileWriter(dotFile)) {
            writer.write(dot);
        }

        ProcessBuilder pb = new ProcessBuilder(
                DOT_PATH,
                "-Tpng",
                dotFile.getAbsolutePath(),
                "-o",
                pngFile.getAbsolutePath()
        );

        pb.redirectErrorStream(true);
        Process process = pb.start();
        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new RuntimeException("Error al ejecutar Graphviz con dot.exe");
        }

        return Files.readAllBytes(pngFile.toPath());
    }
}