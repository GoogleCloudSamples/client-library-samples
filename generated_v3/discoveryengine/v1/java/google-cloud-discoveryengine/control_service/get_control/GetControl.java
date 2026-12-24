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

// [START discoveryengine_v1_controlservice_control_get]
import com.google.cloud.discoveryengine.v1.Control;
import com.google.cloud.discoveryengine.v1.ControlName;
import com.google.cloud.discoveryengine.v1.ControlServiceClient;
import com.google.cloud.discoveryengine.v1.GetControlRequest;

public class GetControl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataStoreId = "example-data-store-id";
    String controlId = "example-control-id";
    getControl(projectId, locationId, dataStoreId, controlId);
  }

  public static void getControl(
      String projectId, String locationId, String dataStoreId, String controlId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name =
          ControlName.ofProjectLocationCollectionDataStoreControlName(
                  projectId, locationId, "default_collection", dataStoreId, controlId)
              .toString();

      GetControlRequest request = GetControlRequest.newBuilder().setName(name).build();

      Control response = client.getControl(request);
      System.out.println("Control name: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Solution type: " + response.getSolutionType());
    }
  }
}
// [END discoveryengine_v1_controlservice_control_get]