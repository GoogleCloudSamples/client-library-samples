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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_evaluationservice_evaluations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1alpha.EvaluationServiceClient;

public class ListEvaluations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listEvaluations(projectId, locationId);
  }

  public static void listEvaluations(String projectId, String locationId) throws Exception {
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      ListEvaluationsRequest request =
          ListEvaluationsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Evaluation evaluation : client.listEvaluations(request).iterateAll()) {
        System.out.println("Evaluation name: " + evaluation.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListEvaluations request failed for project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1alpha_evaluationservice_evaluations_list]