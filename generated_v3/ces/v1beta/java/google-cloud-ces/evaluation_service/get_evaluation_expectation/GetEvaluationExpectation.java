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

// [START ces_v1beta_evaluationservice_evaluationexpectation_get]
import com.google.cloud.ces.v1beta.EvaluationExpectation;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.EvaluationServiceSettings;
import com.google.cloud.ces.v1beta.GetEvaluationExpectationRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class GetEvaluationExpectation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String appId = "example-app_id";
    String evaluationExpectationId = "example-evaluation_expectation_id";
    getEvaluationExpectation(projectId, locationId, appId, evaluationExpectationId);
  }

  public static void getEvaluationExpectation(
      String projectId, String locationId, String appId, String evaluationExpectationId)
      throws Exception {
    // Initialize the client using Application Default Credentials and HTTP/JSON transport
    try (EvaluationServiceClient client =
        EvaluationServiceClient.create(EvaluationServiceSettings.newHttpJsonBuilder().build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluationExpectations/%s",
              projectId, locationId, appId, evaluationExpectationId);

      GetEvaluationExpectationRequest request =
          GetEvaluationExpectationRequest.newBuilder().setName(name).build();

      EvaluationExpectation response = client.getEvaluationExpectation(request);
      System.out.println("Evaluation expectation name: " + response.getName());
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluationexpectation_get]