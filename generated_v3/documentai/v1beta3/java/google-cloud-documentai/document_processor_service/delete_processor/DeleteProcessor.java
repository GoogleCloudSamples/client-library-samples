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

// [START documentai_v1beta3_documentprocessorservice_processor_delete]
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import java.util.concurrent.TimeUnit;

public class DeleteProcessor {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us";
    String processorId = "example-processor-id";
    deleteProcessor(projectId, locationId, processorId);
  }

  /** Deletes a Document AI processor and waits for the operation to complete. */
  public static void deleteProcessor(String projectId, String locationId, String processorId)
      throws Exception {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();
    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/processors/%s", projectId, locationId, processorId);

      // DeleteProcessor is a long-running operation; wait for the operation to complete.
      client.deleteProcessorAsync(name).get(300, TimeUnit.SECONDS);
      System.out.println("Processor deleted successfully: " + name);
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_processor_delete]