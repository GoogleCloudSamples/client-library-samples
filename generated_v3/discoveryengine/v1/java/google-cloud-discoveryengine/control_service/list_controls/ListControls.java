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

// [START discoveryengine_v1_controlservice_controls_list]
import com.google.cloud.discoveryengine.v1.Control;
import com.google.cloud.discoveryengine.v1.ControlServiceClient;

public class ListControls {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    listControls(projectId, locationId, dataStoreId);
  }

  public static void listControls(String projectId, String locationId, String dataStoreId)
      throws Exception {
    // Initialize client that will be closed at the end of the try-with-resources block.
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataStores/%s", projectId, locationId, dataStoreId);

      for (Control control : client.listControls(parent).iterateAll()) {
        System.out.println("Control name: " + control.getName());
        System.out.println("Display name: " + control.getDisplayName());
        System.out.println("Solution type: " + control.getSolutionType());
      }
    }
  }
}
// [END discoveryengine_v1_controlservice_controls_list]