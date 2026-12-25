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

// [START ces_v1beta_evaluationservice_evaluations_list]
import com.google.cloud.ces.v1beta.Evaluation;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.EvaluationServiceSettings;
import com.google.cloud.ces.v1beta.ListEvaluationsRequest;

public class ListEvaluations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    listEvaluations(projectId, locationId, appId);
  }

  /** Lists evaluations for a CES app. */
  public static void listEvaluations(String projectId, String locationId, String appId)
      throws Exception {
    EvaluationServiceSettings settings = EvaluationServiceSettings.newHttpJsonBuilder().build();
    // Initialize client within a try-with-resources block to handle automatic cleanup.
    try (EvaluationServiceClient client = EvaluationServiceClient.create(settings)) {
      String parent =
          String.format("projects/%s/locations/%s/apps/%s", projectId, locationId, appId);

      ListEvaluationsRequest request =
          ListEvaluationsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Evaluation evaluation : client.listEvaluations(request).iterateAll()) {
        System.out.println("Evaluation name: " + evaluation.getName());
      }
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluations_list]