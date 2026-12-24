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

package com.google.cloud.networkconnectivity.v1;

// [START networkconnectivity_v1_hubservice_spokes_list]
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import com.google.cloud.networkconnectivity.v1.Spoke;
import java.io.IOException;

public class ListSpokes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listSpokes(projectId, locationId);
  }

  public static void listSpokes(String projectId, String locationId) throws IOException {
    try (HubServiceClient client = HubServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Spoke spoke : client.listSpokes(parent).iterateAll()) {
        System.out.println("Spoke: " + spoke.getName());
        System.out.println("Hub: " + spoke.getHub());
        System.out.println("State: " + spoke.getState());
      }
    }
  }
}
// [END networkconnectivity_v1_hubservice_spokes_list]