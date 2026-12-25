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

package com.google.cloud.discoveryengine.v1;

// [START discoveryengine_v1_controlservice_control_create]
import com.google.cloud.discoveryengine.v1.Control;
import com.google.cloud.discoveryengine.v1.Control.SynonymsAction;
import com.google.cloud.discoveryengine.v1.ControlServiceClient;
import com.google.cloud.discoveryengine.v1.SearchUseCase;
import com.google.cloud.discoveryengine.v1.SolutionType;
import java.io.IOException;

public class CreateControl {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String dataStoreId = "example-data-store-id";
    String controlId = "example-control-id";
    createControl(projectId, locationId, dataStoreId, controlId);
  }

  public static void createControl(
      String projectId, String locationId, String dataStoreId, String controlId)
      throws IOException {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      Control control =
          Control.newBuilder()
              .setDisplayName("Sample Search Control")
              .setSolutionType(SolutionType.SOLUTION_TYPE_SEARCH)
              .addUseCases(SearchUseCase.SEARCH_USE_CASE_SEARCH)
              .setSynonymsAction(
                  SynonymsAction.newBuilder()
                      .addSynonyms("sample")
                      .addSynonyms("example")
                      .build())
              .build();

      Control response = client.createControl(parent, control, controlId);
      System.out.println("Created Control: " + response.getName());
    }
  }
}
// [END discoveryengine_v1_controlservice_control_create]