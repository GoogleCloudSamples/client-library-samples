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

// [START discoveryengine_v1beta_controlservice_control_get]
import com.google.cloud.discoveryengine.v1beta.Control;
import com.google.cloud.discoveryengine.v1beta.ControlServiceClient;
import com.google.cloud.discoveryengine.v1beta.GetControlRequest;

public class GetControl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String controlId = "example-control_id";
    getControl(projectId, locationId, dataStoreId, controlId);
  }

  public static void getControl(
      String projectId, String locationId, String dataStoreId, String controlId)
      throws Exception {
    // Initialize client that will be closed when the block finishes.
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/default_collection/dataStores/%s/controls/%s",
              projectId, locationId, dataStoreId, controlId);

      GetControlRequest request = GetControlRequest.newBuilder().setName(name).build();

      Control response = client.getControl(request);
      System.out.println("Control name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    }
  }
}
// [END discoveryengine_v1beta_controlservice_control_get]