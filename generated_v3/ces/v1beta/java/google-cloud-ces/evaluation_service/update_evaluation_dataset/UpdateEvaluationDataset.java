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

// [START ces_v1beta_evaluationservice_evaluationdataset_update]
import com.google.cloud.ces.v1beta.EvaluationDataset;
import com.google.cloud.ces.v1beta.EvaluationServiceClient;
import com.google.cloud.ces.v1beta.EvaluationServiceSettings;
import com.google.protobuf.FieldMask;

public class UpdateEvaluationDataset {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project";
    String locationId = "us";
    String appId = "example-app";
    String evaluationDatasetId = "example-evaluation-dataset";
    updateEvaluationDataset(projectId, locationId, appId, evaluationDatasetId);
  }

  /** Updates the display name of an evaluation dataset. */
  public static void updateEvaluationDataset(
      String projectId, String locationId, String appId, String evaluationDatasetId)
      throws Exception {
    // Initialize the HTTP/JSON client using Application Default Credentials (ADC).
    EvaluationServiceSettings settings = EvaluationServiceSettings.newHttpJsonBuilder().build();
    try (EvaluationServiceClient client = EvaluationServiceClient.create(settings)) {
      String datasetName =
          String.format(
              "projects/%s/locations/%s/apps/%s/evaluationDatasets/%s",
              projectId, locationId, appId, evaluationDatasetId);

      EvaluationDataset evaluationDataset =
          EvaluationDataset.newBuilder()
              .setName(datasetName)
              .setDisplayName("Updated Evaluation Dataset")
              .build();

      // Specify the fields to update to prevent unintentional overwrites.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      EvaluationDataset response = client.updateEvaluationDataset(evaluationDataset, updateMask);
      System.out.println("Updated evaluation dataset: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      if (response.hasCreateTime()) {
        System.out.println("Creation date: " + response.getCreateTime());
      }
      if (response.hasUpdateTime()) {
        System.out.println("Update time: " + response.getUpdateTime());
      }
    }
  }
}
// [END ces_v1beta_evaluationservice_evaluationdataset_update]