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

// [START ces_v1beta_evaluationservice_evaluation_delete]
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.EvaluationServiceSettings;
import java.io.IOException;

public class DeleteEvaluation {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String evaluationId = "example-evaluation-id";
    deleteEvaluation(projectId, locationId, appId, evaluationId);
  }

  public static void deleteEvaluation(
      String projectId, String locationId, String appId, String evaluationId) throws IOException {
    // Initialize client that sends requests. The client can be reused for multiple requests.
    try (EvaluationServiceClient client =
        EvaluationServiceClient.create(
            EvaluationServiceSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluations/%s",
              projectId, locationId, appId, evaluationId);

      client.deleteEvaluation(name);
      System.out.println("Deleted evaluation: " + name);
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluation_delete]