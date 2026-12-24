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

// [START documentai_v1beta3_documentprocessorservice_evaluation_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceClient;
import com.google.cloud.documentai.v1beta3.DocumentProcessorServiceSettings;
import com.google.cloud.documentai.v1beta3.Evaluation;
import java.io.IOException;

public class GetEvaluation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    String processorVersionId = "example-processor-version-id";
    String evaluationId = "example-evaluation-id";
    getEvaluation(projectId, locationId, processorId, processorVersionId, evaluationId);
  }

  public static void getEvaluation(
      String projectId,
      String locationId,
      String processorId,
      String processorVersionId,
      String evaluationId)
      throws Exception {
    // Document AI requires regional endpoints for location-based operations.
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentProcessorServiceSettings settings =
        DocumentProcessorServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (DocumentProcessorServiceClient client = DocumentProcessorServiceClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/processors/%s/processorVersions/%s/evaluations/%s",
              projectId, locationId, processorId, processorVersionId, evaluationId);

      Evaluation evaluation = client.getEvaluation(name);

      System.out.println("Evaluation retrieved: " + evaluation.getName());
      System.out.println("Evaluation create time: " + evaluation.getCreateTime());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetEvaluation request failed for evaluation %s in project %s and location %s: %s",
              evaluationId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END documentai_v1beta3_documentprocessorservice_evaluation_get]