package com.baldev.patterns.proxy.lazy;

import com.baldev.patterns.proxy.cache.DocuementSevice;
import com.baldev.patterns.proxy.cache.RealDocumentService;

public class LazyDocumentProxy implements DocuementSevice {

    private volatile DocuementSevice realService;

    @Override
    public String getDocument(String documentId) {

        if (realService == null) {
            synchronized (this) {
                if (realService == null) {
                    realService = new RealDocumentService();
                }
            }
        }

        return realService.getDocument(documentId);
    }
}
