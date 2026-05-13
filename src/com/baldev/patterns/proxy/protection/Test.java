package com.baldev.patterns.proxy.protection;

import com.baldev.patterns.proxy.cache.CachingDocumentProxy;
import com.baldev.patterns.proxy.cache.DocuementSevice;
import com.baldev.patterns.proxy.cache.RealDocumentService;

import java.util.Set;

public class Test {
    public static void main(String[] args) {
        SecurityContext.setCurrentUserRole("ADMIN");

        DocuementSevice cachingDocumentProxy = new CachingDocumentProxy(new RealDocumentService());

        DocuementSevice service =
                new SecuredDocumentProxy(cachingDocumentProxy, Set.of("ADMIN"));

        service.getDocument("doc1");

        SecurityContext.clear();
    }
}
