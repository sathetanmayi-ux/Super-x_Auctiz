package com.core2web.dao;

import java.util.ArrayList;
import java.util.List;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.DealerDocument;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class DealerDocumentDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();


    private String getDocumentKey(
            String documentType) {

        if (documentType == null) {
            return "";
        }

        return documentType
                .trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "_");
    }


    public boolean saveDocument(
            DealerDocument document) {

        if (document == null ||
                document.getDealerId() == null ||
                document.getDealerId().isBlank() ||
                document.getDocumentType() == null ||
                document.getDocumentType().isBlank()) {

            return false;
        }

        try {

            String documentKey =
                    getDocumentKey(
                            document.getDocumentType()
                    );

            db.collection("Dealers")
                    .document(document.getDealerId())
                    .collection("documents")
                    .document(documentKey)
                    .set(document)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    public DealerDocument getDocument(
            String dealerId,
            String documentType) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                documentType == null ||
                documentType.isBlank()) {

            return null;
        }

        try {

            String documentKey =
                    getDocumentKey(documentType);

            DocumentSnapshot snapshot =
                    db.collection("Dealers")
                            .document(dealerId)
                            .collection("documents")
                            .document(documentKey)
                            .get()
                            .get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        DealerDocument.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    public List<DealerDocument> getAllDocuments(
            String dealerId) {

        List<DealerDocument> documents =
                new ArrayList<>();

        if (dealerId == null ||
                dealerId.isBlank()) {

            return documents;
        }

        try {

            QuerySnapshot snapshot =
                    db.collection("Dealers")
                            .document(dealerId)
                            .collection("documents")
                            .get()
                            .get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                DealerDocument dealerDocument =
                        document.toObject(
                                DealerDocument.class
                        );

                if (dealerDocument != null) {

                    documents.add(dealerDocument);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return documents;
    }


    public boolean deleteDocument(
            String dealerId,
            String documentType) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                documentType == null ||
                documentType.isBlank()) {

            return false;
        }

        try {

            String documentKey =
                    getDocumentKey(documentType);

            db.collection("Dealers")
                    .document(dealerId)
                    .collection("documents")
                    .document(documentKey)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    public boolean updateDocumentStatus(
        String dealerId,
        String documentType,
        String status) {

    if (dealerId == null ||
            dealerId.isBlank() ||
            documentType == null ||
            documentType.isBlank() ||
            status == null ||
            status.isBlank()) {

        return false;
    }

    if (!status.equals("Pending") &&
            !status.equals("Approved") &&
            !status.equals("Rejected")) {

        return false;
    }

    try {

        String documentKey =
                getDocumentKey(documentType);

        db.collection("Dealers")
                .document(dealerId)
                .collection("documents")
                .document(documentKey)
                .update("status", status)
                .get();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}
}