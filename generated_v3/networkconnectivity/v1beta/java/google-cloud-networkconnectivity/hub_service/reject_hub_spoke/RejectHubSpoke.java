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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_hubservice_reject_hub_spoke]
import com.google.cloud.networkconnectivity.v1beta.HubName;
import com.google.cloud.networkconnectivity.v1beta.HubServiceClient;
import com.google.cloud.networkconnectivity.v1beta.RejectHubSpokeRequest;
import com.google.cloud.networkconnectivity.v1beta.RejectHubSpokeResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RejectHubSpoke {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String hubId = "example-hub_id";
    String spokeUri = "example-spoke_uri";
    rejectHubSpoke(projectId, hubId, spokeUri);
  }

  public static void rejectHubSpoke(String projectId, String hubId, String spokeUri) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String name = HubName.of(projectId, hubId).toString();

      RejectHubSpokeRequest request =
          RejectHubSpokeRequest.newBuilder()
              .setName(name)
              .setSpokeUri(spokeUri)
              .build();

      // RejectHubSpoke is a long-running operation; wait for operation completion.
      RejectHubSpokeResponse response =
          client.rejectHubSpokeAsync(request).get(5, TimeUnit.MINUTES);

      System.out.println("Spoke rejection completed for: " + spokeUri);
      if (response.hasSpoke()) {
        System.out.println("Rejected spoke state: " + response.getSpoke().getState());
      }
    }
  }
}
// [END networkconnectivity_v1beta_hubservice_reject_hub_spoke]