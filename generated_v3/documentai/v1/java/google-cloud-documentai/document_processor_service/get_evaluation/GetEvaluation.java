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

// [START documentai_v1_documentprocessorservice_evaluation_get]
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1.Evaluation;
import com.google.cloud.documentai.v1.GetEvaluationRequest;
import java.io.IOException;

public class GetEvaluation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    String evaluationId = "example-evaluation-id";
    getEvaluation(projectId, locationId, processorId, processorVersionId, evaluationId);
  }

  /**
   * Retrieves a Document AI processor version evaluation by resource name.
   */
  public static void getEvaluation(
      String projectId,
      String locationId,
      String processorId,
      String processorVersionId,
      String evaluationId)
      throws IOException {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();
    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/processors/%s/processorVersions/%s/evaluations/%s",
              projectId, locationId, processorId, processorVersionId, evaluationId);

      GetEvaluationRequest request = GetEvaluationRequest.newBuilder().setName(name).build();

      try {
        Evaluation evaluation = client.getEvaluation(request);
        System.out.println("Evaluation retrieved successfully: " + evaluation.getName());
        System.out.println("Create time: " + evaluation.getCreateTime());
      } catch (NotFoundException e) {
        System.err.printf(
            "error: failed to get evaluation %s in project %s, location %s, processor %s, version %s: %s%n",
            evaluationId, projectId, locationId, processorId, processorVersionId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END documentai_v1_documentprocessorservice_evaluation_get]