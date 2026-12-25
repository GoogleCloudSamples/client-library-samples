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

// [START ces_v1beta_evaluationservice_evaluationrun_delete]
import com.google.cloud.ces.v1beta.EvaluationRunName;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteEvaluationRun {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String evaluationRunId = "example-evaluation_run_id";
    deleteEvaluationRun(projectId, locationId, appId, evaluationRunId);
  }

  /** Deletes an evaluation run for a Customer Engagement Suite application. */
  public static void deleteEvaluationRun(
      String projectId, String locationId, String appId, String evaluationRunId) throws Exception {
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String name =
          EvaluationRunName.of(projectId, locationId, appId, evaluationRunId).toString();

      // Deletion is an asynchronous long-running operation.
      client.deleteEvaluationRunAsync(name).get(5, TimeUnit.MINUTES);

      System.out.println("Deleted evaluation run: " + name);
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluationrun_delete]