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

// [START ces_v1beta_evaluationservice_evaluationdataset_get]
import com.google.cloud.ces.v1beta.EvaluationDataset;
import com.google.cloud.ces.v1beta.EvaluationDatasetName;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;

public class GetEvaluationDataset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String appId = "example-app-id";
    String evaluationDatasetId = "example-evaluation-dataset-id";
    getEvaluationDataset(projectId, locationId, appId, evaluationDatasetId);
  }

  public static void getEvaluationDataset(
      String projectId, String locationId, String appId, String evaluationDatasetId)
      throws Exception {
    // Initialize client that will be closed automatically with try-with-resources.
    try (EvaluationServiceClient client = EvaluationServiceClient.create()) {
      String name =
          EvaluationDatasetName.of(projectId, locationId, appId, evaluationDatasetId).toString();

      EvaluationDataset evaluationDataset = client.getEvaluationDataset(name);
      System.out.println("Evaluation dataset name: " + evaluationDataset.getName());
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluationdataset_get]