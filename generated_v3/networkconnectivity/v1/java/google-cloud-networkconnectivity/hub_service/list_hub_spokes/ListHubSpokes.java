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

// [START networkconnectivity_v1_hubservice_hubspokes_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import com.google.cloud.networkconnectivity.v1.ListHubSpokesRequest;
import com.google.cloud.networkconnectivity.v1.Spoke;
import java.io.IOException;

public class ListHubSpokes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String hubId = "example-hub_id";
    listHubSpokes(projectId, hubId);
  }

  public static void listHubSpokes(String projectId, String hubId) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String name = String.format("projects/%s/locations/global/hubs/%s", projectId, hubId);
      ListHubSpokesRequest request = ListHubSpokesRequest.newBuilder()
          .setName(name)
          .build();

      for (Spoke spoke : client.listHubSpokes(request).iterateAll()) {
        System.out.println("Spoke: " + spoke.getName());
      }
    } catch (ApiException e) {
      System.err.println("Error: ListHubSpokes request failed for hub " + hubId
          + " in project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END networkconnectivity_v1_hubservice_hubspokes_list]