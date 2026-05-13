package com.baldev.patterns.proxy.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CachingDocumentProxy implements DocuementSevice{

   private final DocuementSevice realService;

   // thread safe cache
    private final Map<String, String> cache = new ConcurrentHashMap<>();

    public CachingDocumentProxy(DocuementSevice realService) {
        this.realService = realService;
    }

    @Override
    public String getDocument(String documentId) {
        return cache.computeIfAbsent(documentId, id -> {
            System.out.println("Cache miss. Loading document: " + id);
            return realService.getDocument(id);
        });
    }
}
