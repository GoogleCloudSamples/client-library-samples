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

package com.google.cloud.apihub.v1;

// [START apihub_v1_apihubdiscovery_discoveredapiobservations_list]
import com.google.cloud.apihub.v1.ApiHubDiscoveryClient;
import com.google.cloud.apihub.v1.DiscoveredApiObservation;
import java.io.IOException;

public class ListDiscoveredApiObservations {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listDiscoveredApiObservations(projectId, locationId);
  }

  public static void listDiscoveredApiObservations(String projectId, String locationId)
      throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);

    // Initialize the client once; reuse it across requests.
    try (ApiHubDiscoveryClient client = ApiHubDiscoveryClient.create()) {
      int count = 0;
      for (DiscoveredApiObservation observation :
          client.listDiscoveredApiObservations(parent).iterateAll()) {
        System.out.println("Discovered API Observation: " + observation.getName());
        count++;
      }
      System.out.println("Total discovered API observations: " + count);
    }
  }
}
// [END apihub_v1_apihubdiscovery_discoveredapiobservations_list]