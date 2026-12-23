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

// [START ces_v1beta_evaluationservice_generate_evaluation]
import com.google.cloud.ces.v1beta.Evaluation;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.GenerateEvaluationRequest;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

public class GenerateEvaluation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String conversationId = "example-conversation_id";
    generateEvaluation(projectId, locationId, appId, conversationId);
  }

  /** Generates a golden evaluation from an existing CES conversation. */
  public static void generateEvaluation(
      String projectId, String locationId, String appId, String conversationId) throws Exception {
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String conversation =
          String.format(
              "projects/%s/locations/%s/apps/%s/conversations/%s",
              projectId, locationId, appId, conversationId);

      GenerateEvaluationRequest request =
          GenerateEvaluationRequest.newBuilder().setConversation(conversation).build();

      // Wait for the long-running operation to complete.
      Evaluation response =
          client.generateEvaluationAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Evaluation generated successfully: " + response.getName());
      if (!response.getDisplayName().isEmpty()) {
        System.out.println("Display Name: " + response.getDisplayName());
      }
      if (response.hasCreateTime()) {
        System.out.println(
            "Create Time: "
                + Instant.ofEpochSecond(
                    response.getCreateTime().getSeconds(),
                    response.getCreateTime().getNanos()));
      }
    }
  }
}
// [END ces_v1beta_evaluationservice_generate_evaluation]