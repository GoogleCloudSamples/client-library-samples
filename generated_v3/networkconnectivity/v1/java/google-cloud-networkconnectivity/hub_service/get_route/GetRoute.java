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

// [START networkconnectivity_v1_hubservice_route_get]
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import com.google.cloud.networkconnectivity.v1.Route;
import java.io.IOException;

public class GetRoute {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String hubId = "example-hub-id";
    String routeTableId = "example-route-table-id";
    String routeId = "example-route-id";
    getRoute(projectId, hubId, routeTableId, routeId);
  }

  public static void getRoute(String projectId, String hubId, String routeTableId, String routeId)
      throws IOException {
    // Initialize the client in a try-with-resources statement to handle cleanup.
    try (HubServiceClient client = HubServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/global/hubs/%s/routeTables/%s/routes/%s",
              projectId, hubId, routeTableId, routeId);

      Route response = client.getRoute(name);

      System.out.println("Route Name: " + response.getName());
      System.out.println("Route Type: " + response.getType());
      System.out.println("Route State: " + response.getState());
    }
  }
}
// [END networkconnectivity_v1_hubservice_route_get]