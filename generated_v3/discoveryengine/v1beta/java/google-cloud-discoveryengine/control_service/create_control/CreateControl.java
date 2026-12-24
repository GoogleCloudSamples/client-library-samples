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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_controlservice_control_create]
import com.google.cloud.discoveryengine.v1beta.Control;
import com.google.cloud.discoveryengine.v1beta.ControlServiceClient;
import com.google.cloud.discoveryengine.v1beta.CreateControlRequest;
import com.google.cloud.discoveryengine.v1beta.DataStoreName;
import com.google.cloud.discoveryengine.v1beta.SearchUseCase;
import com.google.cloud.discoveryengine.v1beta.SolutionType;

public class CreateControl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String controlId = "example-control-id";
    createControl(projectId, locationId, dataStoreId, controlId);
  }

  public static void createControl(
      String projectId, String locationId, String dataStoreId, String controlId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          DataStoreName.ofProjectLocationDataStoreName(projectId, locationId, dataStoreId)
              .toString();

      Control.SynonymsAction synonymsAction =
          Control.SynonymsAction.newBuilder()
              .addSynonyms("television")
              .addSynonyms("tv")
              .build();

      Control control =
          Control.newBuilder()
              .setDisplayName("example-control")
              .setSolutionType(SolutionType.SOLUTION_TYPE_SEARCH)
              .addUseCases(SearchUseCase.SEARCH_USE_CASE_SEARCH)
              .setSynonymsAction(synonymsAction)
              .build();

      CreateControlRequest request =
          CreateControlRequest.newBuilder()
              .setParent(parent)
              .setControl(control)
              .setControlId(controlId)
              .build();

      Control response = client.createControl(request);
      System.out.println("Created Control: " + response.getName());
    }
  }
}
// [END discoveryengine_v1beta_controlservice_control_create]