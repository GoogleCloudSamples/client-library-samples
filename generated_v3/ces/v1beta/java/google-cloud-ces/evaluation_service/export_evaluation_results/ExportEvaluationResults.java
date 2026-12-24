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

package com.google.cloud.ces.v1beta;

// [START ces_v1beta_evaluationservice_export_evaluation_results]
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.EvaluationServiceSettings;
import com.google.cloud.ces.v1beta.ExportEvaluationResultsRequest;
import com.google.cloud.ces.v1beta.ExportEvaluationResultsResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportEvaluationResults {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String evaluationId = "example-evaluation-id";
    String evaluationResultId = "example-evaluation-result-id";
    exportEvaluationResults(projectId, locationId, appId, evaluationId, evaluationResultId);
  }

  public static void exportEvaluationResults(
      String projectId,
      String locationId,
      String appId,
      String evaluationId,
      String evaluationResultId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (EvaluationServiceClient client =
        EvaluationServiceClient.create(EvaluationServiceSettings.newHttpJsonBuilder().build())) {
      String names =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluations/%s/results/%s",
              projectId, locationId, appId, evaluationId, evaluationResultId);
      String parent =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluations/%s",
              projectId, locationId, appId, evaluationId);

      ExportEvaluationResultsRequest request =
          ExportEvaluationResultsRequest.newBuilder()
              .setParent(parent)
              .addNames(names)
              .build();

      // ExportEvaluationResults is a long-running operation; wait for it to complete.
      ExportEvaluationResultsResponse response =
          client.exportEvaluationResultsAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Exported evaluation results: " + response);
    }
  }
}
// [END ces_v1beta_evaluationservice_export_evaluation_results]