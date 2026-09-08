package com.core2web.controller;

import java.io.File;
import java.util.List;
import java.util.UUID;

import com.core2web.dao.DealerDocumentDao;
import com.core2web.model.DealerDocument;

public class DealerDocumentController {

    private final DealerDocumentDao dao =
            new DealerDocumentDao();

    private final ImageUploadController
            imageUploadController =
            new ImageUploadController();


    public DealerDocument uploadDocument(
            String dealerId,
            String documentType,
            File file) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                documentType == null ||
                documentType.isBlank() ||
                file == null ||
                !file.exists()) {

            return null;
        }


      
        String cloudinaryUrl =
                imageUploadController
                        .documentUpload(file);


        if (cloudinaryUrl == null ||
                cloudinaryUrl.isBlank()) {

            return null;
        }


        String documentId =
                UUID.randomUUID().toString();


        DealerDocument document =
                new DealerDocument(
                        documentId,
                        dealerId,
                        documentType,
                        file.getName(),
                        cloudinaryUrl
                );


      
        boolean saved =
                dao.saveDocument(document);


        if (saved) {

            return document;
        }

        return null;
    }


    public boolean saveDocument(
            DealerDocument document) {

        return dao.saveDocument(document);
    }


    public DealerDocument getDocument(
            String dealerId,
            String documentType) {

        return dao.getDocument(
                dealerId,
                documentType
        );
    }


    public List<DealerDocument> getAllDocuments(
            String dealerId) {

        return dao.getAllDocuments(dealerId);
    }


    public boolean deleteDocument(
            String dealerId,
            String documentType) {

        return dao.deleteDocument(
                dealerId,
                documentType
        );
    }
    public boolean updateDocumentStatus(
        String dealerId,
        String documentType,
        String status) {

    return dao.updateDocumentStatus(
            dealerId,
            documentType,
            status
    );
}
}