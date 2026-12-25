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

// [START documentai_v1beta3_documentservice_datasetschema_get]
import com.google.cloud.documentai.v1beta3.DatasetSchema;
import com.google.cloud.documentai.v1beta3.DocumentServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentServiceSettings;
import com.google.cloud.documentai.v1beta3.GetDatasetSchemaRequest;

public class GetDatasetSchema {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String processorId = "example-processor_id";
    getDatasetSchema(projectId, locationId, processorId);
  }

  /** Gets the dataset schema for a Document AI processor. */
  public static void getDatasetSchema(String projectId, String locationId, String processorId)
      throws Exception {
    DocumentServiceSettings settings =
        DocumentServiceSettings.newBuilder()
            .setEndpoint(String.format("%s-documentai.googleapis.com:443", locationId))
            .build();

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset/datasetSchema",
              projectId, locationId, processorId);

      GetDatasetSchemaRequest request =
          GetDatasetSchemaRequest.newBuilder().setName(name).build();

      DatasetSchema response = client.getDatasetSchema(request);

      System.out.println("Dataset schema name: " + response.getName());
    }
  }
}
// [END documentai_v1beta3_documentservice_datasetschema_get]