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

// [START networkconnectivity_v1beta_hubservice_hub_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkconnectivity.v1beta.Hub;
import com.google.cloud.networkconnectivity.v1beta.HubServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateHub {

  public static void main(String[] args) throws Exception {
    String hubId = "example-hub-id";
    String projectId = "example-project-id";
    createHub(hubId, projectId);
  }

  public static void createHub(String hubId, String projectId) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      String parent = String.format("projects/%s/locations/global", projectId);
      Hub hub =
          Hub.newBuilder()
              .setDescription("Sample Network Connectivity Center Hub")
              .build();

      Hub response = client.createHubAsync(parent, hub, hubId).get();
      System.out.println("Created hub: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateHub request failed for hub "
              + hubId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateHub operation failed for hub "
              + hubId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateHub operation was interrupted for hub "
              + hubId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END networkconnectivity_v1beta_hubservice_hub_create]