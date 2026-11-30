package com.kodewala.printoutApp;



public class PrintDocumentTest {

    public static void main(String[] args) {

        PrintDocument doc = new PrintDocument(
            "DOC-101",
            "resume.pdf",
            "PDF",
            10,
            2.5
        );
        
//        PrintDocument doc2 = new PrintDocument(
//                "DOC-102",
//                "resume.pdf",
//                "PDF",
//                9,
//                2.1
//            );

        
        PrintDocument doc2 = doc;
        PrintDocument doc3 = doc2;
        
        doc = null;
        doc2 = null;
        
        
               
        Customer cs =  new Customer("CUST1", "Shubham");
        System.out.println(cs.getCustomerName() + " "  + cs.getCustomerId());
        cs.addDocument(doc);
        cs.addDocument(doc2);
        doc.setPageCount(30);
        
        
        cs.displayCustomerDocuments();
        System.out.println(cs.getDocuments().size());
    }
}
