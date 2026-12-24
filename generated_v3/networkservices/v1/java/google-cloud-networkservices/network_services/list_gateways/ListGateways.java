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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_networkservices_gateways_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.Gateway;
import com.google.cloud.networkservices.v1.NetworkServicesClient;

public class ListGateways {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listGateways(projectId, locationId);
  }

  public static void listGateways(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Gateway gateway : client.listGateways(parent).iterateAll()) {
        System.out.println("Gateway: " + gateway.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListGateways request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_gateways_list]