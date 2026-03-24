package com.Pojo;


	//package com.netz.example.demo2.Pojo;
	//
	//import java.io.BufferedReader;
	//import java.io.InputStreamReader;
	//
	//public class XlsxToTxtConverter {
	//
//	    public static void main(String[] args) {
	//
//	        try {
	//
////	            String inputFile = "/home/kumar/Desktop/CBS backend dump.xlsx";   // Change path
////	            String outputDir = "/home/kumar/Desktop/";             // Output folder
	//
//	            // LibreOffice command
//	            String[] command = {
//	                    "libreoffice",
//	                    "--headless",
//	                    "--convert-to",
//	                    "csv",
//	                    "--outdir",
//	                    "/home/kumar/Desktop",
//	                    "/home/kumar/Akash/GL/ATM ACQ INTERNATIONAL.xlsx"
//	            };
	//
//	            ProcessBuilder processBuilder = new ProcessBuilder(command);
//	            processBuilder.redirectErrorStream(true);
	//
//	            Process process = processBuilder.start();
	//
//	            BufferedReader reader =
//	                    new BufferedReader(new InputStreamReader(process.getInputStream()));
	//
//	            String line;
//	            while ((line = reader.readLine()) != null) {
//	                System.out.println(line);
//	            }
	//
//	            int exitCode = process.waitFor();
//	            System.out.println("Conversion finished. Exit code: " + exitCode);
	//
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
//	    }
	//}







	import java.io.BufferedReader;
	import java.io.File;
	import java.io.InputStreamReader;
	public class xlsxtocsvconvertion {

	    public static void main(String[] args) {

	        try {

	            // Folder containing Excel files
	            String inputFolder = "/home/kumar/Desktop/toshare/11-03-2026/Final Amended Credit Card Payment through BBPS Product";

	            // Output folder
	            String outputFolder = "/home/kumar/Desktop/toshare/11-03-2026/Final Amended Credit Card Payment through BBPS Product/CSVConversion/";

	            File folder = new File(inputFolder);
	            File[] files = folder.listFiles();

	            if (files == null) {
	                System.out.println("No files found in folder");
	                return;
	            }

	            for (File file : files) {

	                // Check only Excel files
	                if (file.getName().endsWith(".xlsx") || file.getName().endsWith(".xls")) {

	                    System.out.println("Converting: " + file.getName());

	                    String[] command = {
	                            "libreoffice",
	                            "--headless",
	                            "--convert-to",
	                            "csv",
	                            "--outdir",
	                            outputFolder,
	                            file.getAbsolutePath()
	                    };

	                    ProcessBuilder processBuilder = new ProcessBuilder(command);
	                    processBuilder.redirectErrorStream(true);

	                    Process process = processBuilder.start();

	                    BufferedReader reader =
	                            new BufferedReader(new InputStreamReader(process.getInputStream()));

	                    String line;
	                    while ((line = reader.readLine()) != null) {
	                        System.out.println(line);
	                    }

	                    int exitCode = process.waitFor();
	                    System.out.println(file.getName() + " conversion finished. Exit code: " + exitCode);
	                }
	            }

	            System.out.println("All files processed.");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


