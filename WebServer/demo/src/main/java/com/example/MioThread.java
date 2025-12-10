package com.example;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MioThread extends Thread {
    Socket s;

    public MioThread(Socket s) {
        this.s = s;
    }

    private static String getContentType(File f) {
        String fileName = f.getName();
        String estensione = fileName.split(".")[1];
        if (estensione.equals("html")) {
            return "text/html";
        }
        return estensione;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            DataOutputStream outBinary = new DataOutputStream(s.getOutputStream());

            String firstLine = in.readLine();
            System.out.println("------");
            System.out.println(firstLine);
            System.out.println("------");
            String[] a = firstLine.split(" ");

            String method = a[0];
            String path = a[1];
            int contentLenght = 0;
            String stringa;

            do {
                stringa = in.readLine();
                System.out.println(stringa);
            } while (!stringa.isEmpty());
            System.out.println("Richiesta terminata!");

            if (method.equals("POST")) {
                /* 
                 * private static String readBody(BufferedReader in, int contentLength) throws
                 * IOException {
                 * if (contentLength <= 0) {
                 * return "";
                 * }
                 * char[] buf = new char[contentLength];
                 * int read = 0;
                 * while (read < contentLength) {
                 * int n = in.read(buf, read, contentLength - read);
                 * if (n == -1) {
                 * break;
                 * }
                 * read += n;
                 * }
                 * return new String(buf, 0, read);
                 * }
                 */
            }

            if (method.equals("GET")) {
                File file = new File("ProgettoFabbri" + path);
                if (path.endsWith("/")) {
                    System.out.println("HTTP/1.1 REDIRECT 302");
                    if (file.exists()) {
                        out.println("HTTP/1.1 200 OK");
                        out.println("Content-Length: " + file.length() + "");
                        out.println("Content-Type: " + getContentType("application/octet-stream") + "");
                        out.println("");
                        FileInputStream input = new FileInputStream(file);
                        byte[] buf = new byte[8192];
                        int n;
                        while ((n = input.read(buf)) != -1) {
                            outBinary.write(buf, 0, n);
                        }
                        input.close();    
                    } else {
                        String response = "pagina non trovata";
                        out.println("HTTP/1.1 404 NOT FOUND");
                        out.println("Content-Type: text/html");
                        out.println("Content-Length: " + response.length());
                        out.println("Server: FabbriServer");
                        out.println("");
                        out.println(response);
                    }
                } else if (method.equals("HEAD")) {
                    if (path.endsWith("/")) {
                        File indexFile = new File(file, "index.html");
                        if (indexFile.exists()) {
                            sendHeaders(indexFile, out);
                        } else {
                            sendHeaders(file, out);
                        }
                    } else {
                        if (file.exists()) {
                            sendHeaders(file, out);
                        } else {
                            sendNotFound(out);
                        }
                    }
                } else if (method.equals("POST")) {
                    
                }


            }


            } else if (method.equals("HEAD")) {
                if (path.endsWith("/")) {
                    path = path + "index.html";
                }

            }

           s.close();
        }catch()
    }
    Exception e()
    {
        e.printStackTrace();
    }

