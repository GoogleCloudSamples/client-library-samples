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

// [START networkconnectivity_v1_hubservice_hubs_list]
import com.google.cloud.networkconnectivity.v1.Hub;
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import java.io.IOException;

public class ListHubs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listHubs(projectId);
  }

  public static void listHubs(String projectId) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String parent = String.format("projects/%s/locations/global", projectId);

      for (Hub hub : client.listHubs(parent).iterateAll()) {
        System.out.println("Hub: " + hub.getName());
        System.out.println("State: " + hub.getState());
        System.out.println("Description: " + hub.getDescription());
      }
    }
  }
}
// [END networkconnectivity_v1_hubservice_hubs_list]