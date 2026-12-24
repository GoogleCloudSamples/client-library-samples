// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.developerknowledge.v1;

// [START developerknowledge_v1_developerknowledge_batch_get_documents]
import com.google.developers.knowledge.v1.BatchGetDocumentsRequest;
import com.google.developers.knowledge.v1.BatchGetDocumentsResponse;
import com.google.developers.knowledge.v1.DeveloperKnowledgeClient;
import com.google.developers.knowledge.v1.Document;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class BatchGetDocuments {

  public static void main(String[] args) throws IOException {
    String documentId = "docs.cloud.google.com/storage/docs/creating-buckets";
    batchGetDocuments(documentId);
  }

  public static void batchGetDocuments(String documentId) throws IOException {
    try (DeveloperKnowledgeClient client = DeveloperKnowledgeClient.create()) {
      List<String> names = Collections.singletonList("documents/" + documentId);

      BatchGetDocumentsRequest request =
          BatchGetDocumentsRequest.newBuilder()
              .addAllNames(names)
              .build();

      BatchGetDocumentsResponse response = client.batchGetDocuments(request);
      for (Document document : response.getDocumentsList()) {
        System.out.println("Retrieved document: " + document.getName());
      }
    }
  }
}
// [END developerknowledge_v1_developerknowledge_batch_get_documents]