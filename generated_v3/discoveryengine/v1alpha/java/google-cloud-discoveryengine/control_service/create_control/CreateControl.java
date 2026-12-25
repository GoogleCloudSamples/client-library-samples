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

// [START discoveryengine_v1alpha_controlservice_control_create]
import com.google.cloud.discoveryengine.v1alpha.Control;
import com.google.cloud.discoveryengine.v1alpha.ControlServiceClient;
import com.google.cloud.discoveryengine.v1alpha.CreateControlRequest;
import com.google.cloud.discoveryengine.v1alpha.SearchUseCase;
import com.google.cloud.discoveryengine.v1alpha.SolutionType;

public class CreateControl {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String controlId = "example-control-id";
    String projectId = "example-project-id";
    createControl(locationId, dataStoreId, controlId, projectId);
  }

  public static void createControl(
      String locationId, String dataStoreId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      Control.SynonymsAction synonymsAction =
          Control.SynonymsAction.newBuilder()
              .addSynonyms("example")
              .addSynonyms("sample")
              .build();

      Control control =
          Control.newBuilder()
              .setDisplayName("Example Search Control")
              .setSolutionType(SolutionType.SOLUTION_TYPE_SEARCH)
              .addUseCases(SearchUseCase.SEARCH_USE_CASE_SEARCH)
              .setSynonymsAction(synonymsAction)
              .build();

      CreateControlRequest request =
          CreateControlRequest.newBuilder()
              .setParent(parent)
              .setControlId(controlId)
              .setControl(control)
              .build();

      Control response = client.createControl(request);
      System.out.println("Created control: " + response.getName());
    }
  }
}
// [END discoveryengine_v1alpha_controlservice_control_create]