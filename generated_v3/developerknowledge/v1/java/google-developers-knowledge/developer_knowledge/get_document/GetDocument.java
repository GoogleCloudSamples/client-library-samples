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

package com.google.developers.knowledge.v1;

// [START developerknowledge_v1_developerknowledge_document_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.developers.knowledge.v1.DeveloperKnowledgeClient;
import com.google.developers.knowledge.v1.Document;
import com.google.developers.knowledge.v1.GetDocumentRequest;

public class GetDocument {

  public static void main(String[] args) throws Exception {
    String documentId = "example-document_id";
    getDocument(documentId);
  }

  public static void getDocument(String documentId) throws Exception {
    try (DeveloperKnowledgeClient client = DeveloperKnowledgeClient.create()) {
      String name = String.format("documents/%s", documentId);

      GetDocumentRequest request = GetDocumentRequest.newBuilder()
          .setName(name)
          .build();

      Document document = client.getDocument(request);
      System.out.println("Document name: " + document.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the document exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDocument request failed for document " + documentId + ": " + e.getMessage());
    }
  }
}
// [END developerknowledge_v1_developerknowledge_document_get]