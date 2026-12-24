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

// [START discoveryengine_v1alpha_controlservice_control_get]
import com.google.cloud.discoveryengine.v1alpha.Control;
import com.google.cloud.discoveryengine.v1alpha.ControlServiceClient;
import com.google.cloud.discoveryengine.v1alpha.GetControlRequest;

public class GetControl {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataStoreId = "example-data_store_id";
    String controlId = "example-control_id";
    String projectId = "example-project_id";
    getControl(locationId, dataStoreId, controlId, projectId);
  }

  public static void getControl(
      String locationId, String dataStoreId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/collections/default_collection/dataStores/%s/controls/%s",
              projectId, locationId, dataStoreId, controlId);

      GetControlRequest request = GetControlRequest.newBuilder().setName(name).build();
      Control response = client.getControl(request);

      System.out.println("Retrieved control: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Solution type: " + response.getSolutionType());
    }
  }
}
// [END discoveryengine_v1alpha_controlservice_control_get]