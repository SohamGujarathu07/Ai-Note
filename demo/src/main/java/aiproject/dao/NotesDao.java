package aiproject.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import aiproject.Configuration.FirebaseInitilization;
import aiproject.model.Note;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;

public class NotesDao {
    public static Firestore ai_db;
    static {
        ai_db = FirebaseInitilization.getFirestore();
    }

    public void addData(String ai_collection, String ai_document, Note ai_data)
            throws InterruptedException, ExecutionException {
        DocumentReference ai_docRef = ai_db.collection(ai_collection).document(ai_document);
        ApiFuture<WriteResult> pi_result = ai_docRef.set(ai_data);
        pi_result.get();
    }

    public List<Note> getDataList(String ai_collection, String ai_userName)
            throws ExecutionException, InterruptedException {
        try {
            CollectionReference ai_colRef = ai_db.collection(ai_collection);
            // Query to filter notes where userName field matches the provided userName
            Query query = ai_colRef.whereEqualTo("userName",
                    ai_userName);
            ApiFuture<QuerySnapshot> ai_querySnapshotFuture = query.get();
            QuerySnapshot ai_querySnapshot = ai_querySnapshotFuture.get();
            List<QueryDocumentSnapshot> ai_documents = ai_querySnapshot.getDocuments();
            List<Note> ai_noteList = new ArrayList<>();
            for (QueryDocumentSnapshot ai_document : ai_documents) {
                Note note = ai_document.toObject(Note.class);
                ai_noteList.add(note);
            }
            return ai_noteList;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}
