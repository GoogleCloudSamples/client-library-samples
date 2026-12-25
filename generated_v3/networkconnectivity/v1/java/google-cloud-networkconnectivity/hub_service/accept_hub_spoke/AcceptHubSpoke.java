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

// [START networkconnectivity_v1_hubservice_accept_hub_spoke]
import com.google.cloud.networkconnectivity.v1.AcceptHubSpokeRequest;
import com.google.cloud.networkconnectivity.v1.AcceptHubSpokeResponse;
import com.google.cloud.networkconnectivity.v1.HubName;
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AcceptHubSpoke {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String hubId = "example-hub_id";
    String spokeUri = "example-spoke_uri";
    acceptHubSpoke(projectId, hubId, spokeUri);
  }

  public static void acceptHubSpoke(String projectId, String hubId, String spokeUri)
      throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String name = HubName.of(projectId, hubId).toString();

      AcceptHubSpokeRequest request =
          AcceptHubSpokeRequest.newBuilder()
              .setName(name)
              .setSpokeUri(spokeUri)
              .build();

      // AcceptHubSpoke initiates a long-running operation; wait for resolution.
      AcceptHubSpokeResponse response =
          client.acceptHubSpokeAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Accepted spoke: " + response.getSpoke().getName());
      System.out.println("Spoke state: " + response.getSpoke().getState());
    }
  }
}
// [END networkconnectivity_v1_hubservice_accept_hub_spoke]