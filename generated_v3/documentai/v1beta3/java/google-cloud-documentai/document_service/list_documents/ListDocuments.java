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

package com.google.cloud.documentai.v1beta3;

// [START documentai_v1beta3_documentservice_documents_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1beta3.DocumentMetadata;
import com.google.cloud.documentai.v1beta3.DocumentServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentServiceSettings;
import com.google.cloud.documentai.v1beta3.ListDocumentsRequest;

public class ListDocuments {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    listDocuments(projectId, locationId, processorId);
  }

  public static void listDocuments(String projectId, String locationId, String processorId)
      throws Exception {
    // Initialize the client with the regional endpoint.
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentServiceSettings settings =
        DocumentServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String dataset =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset",
              projectId, locationId, processorId);

      ListDocumentsRequest request =
          ListDocumentsRequest.newBuilder()
              .setDataset(dataset)
              .build();

      for (DocumentMetadata documentMetadata : client.listDocuments(request).iterateAll()) {
        System.out.printf("Document ID: %s%n", documentMetadata.getDocumentId());
      }
      System.out.println("Listed documents successfully.");
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the dataset exists and the processor ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListDocuments request failed for processor "
              + processorId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1beta3_documentservice_documents_list]