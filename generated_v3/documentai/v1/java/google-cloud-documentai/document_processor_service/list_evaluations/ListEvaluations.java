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

package com.google.cloud.documentai.v1;

// [START documentai_v1_documentprocessorservice_evaluations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.Evaluation;
import com.google.cloud.documentai.v1.ListEvaluationsRequest;
import com.google.cloud.documentai.v1.ProcessorVersionName;
import java.io.IOException;

public class ListEvaluations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    listEvaluations(projectId, locationId, processorId, processorVersionId);
  }

  public static void listEvaluations(
      String projectId, String locationId, String processorId, String processorVersionId)
      throws IOException {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String parent =
          ProcessorVersionName.of(projectId, locationId, processorId, processorVersionId)
              .toString();

      ListEvaluationsRequest request =
          ListEvaluationsRequest.newBuilder().setParent(parent).build();

      for (Evaluation evaluation : client.listEvaluations(request).iterateAll()) {
        System.out.println("Evaluation: " + evaluation.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListEvaluations request failed for processor version "
              + processorVersionId
              + " in processor "
              + processorId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1_documentprocessorservice_evaluations_list]