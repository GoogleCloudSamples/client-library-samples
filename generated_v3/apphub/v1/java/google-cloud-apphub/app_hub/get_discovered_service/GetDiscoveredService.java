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

package com.google.cloud.apphub.v1;

// [START apphub_v1_apphub_discoveredservice_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.apphub.v1.AppHubClient;
import com.google.cloud.apphub.v1.DiscoveredService;
import com.google.cloud.apphub.v1.DiscoveredServiceName;
import java.io.IOException;

public class GetDiscoveredService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String discoveredServiceId = "example-discovered_service_id";
    getDiscoveredService(projectId, locationId, discoveredServiceId);
  }

  public static void getDiscoveredService(
      String projectId, String locationId, String discoveredServiceId) throws Exception {
    // Initialize the client that will be used to send requests.
    // This client only needs to be created once, and can be reused for multiple requests.
    try (AppHubClient client = AppHubClient.create()) {
      String name =
          DiscoveredServiceName.of(projectId, locationId, discoveredServiceId).toString();

      DiscoveredService discoveredService = client.getDiscoveredService(name);

      System.out.println("Discovered Service Name: " + discoveredService.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDiscoveredService request failed for service %s in location %s and project %s: %s",
              discoveredServiceId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END apphub_v1_apphub_discoveredservice_get]