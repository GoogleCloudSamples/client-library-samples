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

// [START ces_v1beta_evaluationservice_export_evaluation_runs]
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.ExportEvaluationRunsRequest;
import com.google.cloud.ces.v1beta.ExportEvaluationRunsResponse;

public class ExportEvaluationRuns {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String evaluationRunId = "example-evaluation-run-id";
    exportEvaluationRuns(projectId, locationId, appId, evaluationRunId);
  }

  public static void exportEvaluationRuns(
      String projectId, String locationId, String appId, String evaluationRunId)
      throws Exception {
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);
      String names =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluationRuns/%s",
              projectId, locationId, appId, evaluationRunId);

      ExportEvaluationRunsRequest request =
          ExportEvaluationRunsRequest.newBuilder()
              .setParent(parent)
              .addNames(names)
              .build();

      // Export evaluation runs as a long-running operation and wait for completion.
      ExportEvaluationRunsResponse response = client.exportEvaluationRunsAsync(request).get();
      System.out.println("Exported evaluation runs successfully: " + response);
    }
  }
}
// [END ces_v1beta_evaluationservice_export_evaluation_runs]