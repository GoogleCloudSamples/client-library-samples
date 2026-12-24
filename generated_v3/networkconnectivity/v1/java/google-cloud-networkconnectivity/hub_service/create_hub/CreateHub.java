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

// [START networkconnectivity_v1_hubservice_hub_create]
import com.google.cloud.networkconnectivity.v1.Hub;
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import java.time.Instant;

public class CreateHub {

  public static void main(String[] args) throws Exception {
    String hubId = "example-hub-id";
    String projectId = "example-project-id";
    createHub(hubId, projectId);
  }

  /** Creates a Network Connectivity Center hub in the specified project. */
  public static void createHub(String hubId, String projectId) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String parent = String.format("projects/%s/locations/global", projectId);
      Hub hub = Hub.newBuilder()
          .setDescription("Example Network Connectivity Center Hub")
          .build();

      // CreateHub is a long-running operation; wait for it to complete.
      Hub response = client.createHubAsync(parent, hub, hubId).get();
      System.out.println("Hub created: " + response.getName());
      if (response.hasCreateTime()) {
        Instant createTime =
            Instant.ofEpochSecond(
                response.getCreateTime().getSeconds(), response.getCreateTime().getNanos());
        System.out.println("Creation Date: " + createTime);
      }
      System.out.println("Description: " + response.getDescription());
      System.out.println("State: " + response.getState());
      System.out.println("Unique ID: " + response.getUniqueId());
    }
  }
}
// [END networkconnectivity_v1_hubservice_hub_create]