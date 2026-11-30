package com.kodewala.printoutApp;

public class PrintDocument {

	private String documentId;
	private String fileName;
	private String fileType;
	private int pageCount;
	private double fileSizeMB;
	
	
	
	public PrintDocument(String documentId, String fileName, String fileType, int pageCount, double fileSizeMB) {
		
		setDocumentId(documentId);
		setFileName(fileName);
		setFileType(fileType);
		setPageCount(pageCount);
		setFileSizeMB(fileSizeMB);
		
		 validateFileFormat(fileName, fileType);
		
	}



	public String getDocumentId() {
		return documentId;
	}



	public void setDocumentId(String documentId) {
		
		if (documentId == null ) { 
			throw new NullPointerException("Document ID cannot be null.");
		}
		
		if (documentId.isBlank()) {
			throw new IllegalArgumentException("Document ID cannot be empty.");
		}
		this.documentId = documentId;
	}



	public String getFileName() {
		return fileName;
	}



	public void setFileName(String fileName) {
		if (fileName == null || fileName.isBlank()) {
			 throw new IllegalArgumentException("File name cannot be empty");
		} else {
		    String name = fileName.toLowerCase();

		    boolean validExtension =
		            name.endsWith(".pdf") ||
		            name.endsWith(".jpg") ||
		            name.endsWith(".png");

		    if (!validExtension) {
		    	throw new IllegalArgumentException ("Invalid file extension");
		    }
		}
		this.fileName = fileName;
	}



	public String getFileType() {
		return fileType;
	}



	public void setFileType(String fileType) {
		
	    if (fileType == null || fileType.isBlank()) {
	    	throw new IllegalArgumentException("File name cannot be empty");
	    }

	    boolean isValid = fileType.equalsIgnoreCase("PDF")
	                   || fileType.equalsIgnoreCase("JPG")
	                   || fileType.equalsIgnoreCase("PNG");

	    if (!isValid) {
	       throw new IllegalArgumentException("Invalid file type");
	    }

	    this.fileType = fileType.toUpperCase();

	}
	
	private void validateFileFormat(String fileName, String fileType) {
		
		String name = fileName.toLowerCase();
		String type = fileType.toLowerCase();
		
		boolean isMatching =
                (name.endsWith(".pdf") && type.equals("pdf")) ||
                (name.endsWith(".jpg") && type.equals("jpg")) ||
                (name.endsWith(".png") && type.equals("png"));

        if (!isMatching) {
            throw new IllegalArgumentException(
                "File name and file type do not match."
            );
        }
		
	}



	public int getPageCount() {
		return pageCount;
	}



	public void setPageCount(int pageCount) {
		
		if(pageCount <= 0) {
			throw new  IllegalArgumentException(" Page count should be more than zero");
		}
		this.pageCount = pageCount;
	}



	public double getFileSizeMB() {
		return fileSizeMB;
	}



	public void setFileSizeMB(double fileSizeMB) {
		if (fileSizeMB <= 0) {
			throw new IllegalArgumentException("Invalid File Size");
		}
		this.fileSizeMB = fileSizeMB;
	}
	
	public void displayDocumentDetails() {

        System.out.println("Document ID: " + documentId);
        System.out.println("File Name: " + fileName);
        System.out.println("File Type: " + fileType);
        System.out.println("Page Count: " + pageCount);
        System.out.println("File Size: " + fileSizeMB + " MB");
    }
	
	
	
	
}
