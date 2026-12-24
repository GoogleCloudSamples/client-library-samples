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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionmaps_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkconnectivity.v1.CrossNetworkAutomationServiceClient;
import com.google.cloud.networkconnectivity.v1.ServiceConnectionMap;

public class ListServiceConnectionMaps {

  public static void main(String[] args) throws Exception {
    // Provide the Google Cloud project ID and location ID.
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listServiceConnectionMaps(projectId, locationId);
  }

  public static void listServiceConnectionMaps(String projectId, String locationId)
      throws Exception {
    try (CrossNetworkAutomationServiceClient client =
        CrossNetworkAutomationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (ServiceConnectionMap serviceConnectionMap :
          client.listServiceConnectionMaps(parent).iterateAll()) {
        System.out.println("Service connection map: " + serviceConnectionMap.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListServiceConnectionMaps request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionmaps_list]