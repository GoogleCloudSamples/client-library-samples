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

// [START documentai_v1beta3_documentservice_datasetschema_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1beta3.DatasetSchema;
import com.google.cloud.documentai.v1beta3.DocumentSchema;
import com.google.cloud.documentai.v1beta3.DocumentServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentServiceSettings;
import com.google.cloud.documentai.v1beta3.UpdateDatasetSchemaRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateDatasetSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    updateDatasetSchema(projectId, locationId, processorId);
  }

  public static void updateDatasetSchema(String projectId, String locationId, String processorId)
      throws Exception {
    // Document AI calls require location-specific service endpoints.
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentServiceSettings settings =
        DocumentServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String datasetSchemaName =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset/datasetSchema",
              projectId, locationId, processorId);

      DocumentSchema documentSchema =
          DocumentSchema.newBuilder()
              .setDescription("Updated schema description")
              .build();

      DatasetSchema datasetSchema =
          DatasetSchema.newBuilder()
              .setName(datasetSchemaName)
              .setDocumentSchema(documentSchema)
              .build();

      // The Document AI API only supports updating the top-level document_schema field in the mask.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("document_schema").build();

      UpdateDatasetSchemaRequest request =
          UpdateDatasetSchemaRequest.newBuilder()
              .setDatasetSchema(datasetSchema)
              .setUpdateMask(updateMask)
              .build();

      DatasetSchema response = client.updateDatasetSchema(request);
      System.out.println("Updated dataset schema: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateDatasetSchema request failed for processor "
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
// [END documentai_v1beta3_documentservice_datasetschema_update]