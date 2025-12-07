package com.pedro.httpServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SimpleHTTPServer {

    public static void main(String args[]) {
        int port = 8080;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Servidor iniciado na porta " + port);
            System.out.println("Acesse: http://localhost:" + port);

            while (true) {
                // Aceita a conexão (Bloqueante)
                try (Socket socket = server.accept()) {
                    System.out.println("Nova conexão recebida: " + socket.getInetAddress());

                    // Ler a requisição do navegador (Apenas para log)
                    InputStreamReader isr = new InputStreamReader(socket.getInputStream());
                    BufferedReader reader = new BufferedReader(isr);
                    String line = reader.readLine();
                    // Imprime apenas a primeira linha do request (ex: GET / HTTP/1.1)
                    if (line != null) System.out.println("Request: " + line); 

                    // 3. Preparar a resposta HTML e CSS básico
                    String htmlContent = "<html>" +
                            "<head>" +
                            "<meta charset='UTF-8'>" +
                            "<style>body { font-family: sans-serif; text-align: center; margin-top: 50px; background-color: #f0f0f0; }</style>" +
                            "</head>" +
                            "<body>" +
                            "<h1>Trabalho Final: Introdução à Computação</h1>" +
                            "<p>Servidor HTTP construído do zero com Java Sockets.</p>" +
                            "<div style='padding: 20px; background: white; border-radius: 8px; display: inline-block;'>" +
                            "<p>Status: <strong>Online</strong> \u2705</p>" +
                            "</div>" +
                            "</body>" +
                            "</html>";

                    // Montar o Cabeçalho HTTP (O Protocolo)
                    String httpResponse = "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: text/html; charset=UTF-8\r\n" +
                            "Content-Length: " + htmlContent.getBytes(StandardCharsets.UTF_8).length + "\r\n" +
                            "\r\n" + // Linha em branco obrigatória entre header e body
                            htmlContent;

                    // Enviar a resposta
                    OutputStream output = socket.getOutputStream();
                    output.write(httpResponse.getBytes(StandardCharsets.UTF_8));
                    output.flush(); // Garante que tudo foi enviado
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
