package com.baldev.patterns.proxy.protection;

import com.baldev.patterns.proxy.cache.CachingDocumentProxy;
import com.baldev.patterns.proxy.cache.DocuementSevice;

import java.util.Set;

public class SecuredDocumentProxy implements DocuementSevice {

    private final DocuementSevice service;
    private final Set<String> allowedRoles;

    public SecuredDocumentProxy(DocuementSevice service, Set<String> allowedRoles) {
        this.service =  service;
        this.allowedRoles = allowedRoles;
    }


    @Override
    public String getDocument(String documentId) {
       String currentRole = SecurityContext.getCurrentUserRole();
       if(!allowedRoles.contains(currentRole)){
           throw new SecurityException("Access Denied");
       }

        return service.getDocument(documentId);
    }
}
