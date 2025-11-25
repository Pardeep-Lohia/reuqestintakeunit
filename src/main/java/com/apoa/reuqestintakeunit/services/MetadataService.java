package com.apoa.reuqestintakeunit.services;

import org.springframework.stereotype.Service;

@Service
public class MetadataService {

    public void audit(String requestId, String cleaned) {
        System.out.println("AUDIT LOG -> " + requestId + " :: " + cleaned.hashCode());
    }
    
}
