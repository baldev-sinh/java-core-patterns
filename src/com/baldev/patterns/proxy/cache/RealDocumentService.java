package com.baldev.patterns.proxy.cache;

public class RealDocumentService implements DocuementSevice{

    @Override
    public String getDocument(String documentId) {
        simulateSlowCall();
        return "Document Data for: " + documentId;
    }

    private void simulateSlowCall(){
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
