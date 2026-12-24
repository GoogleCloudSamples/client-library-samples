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

// [START networkconnectivity_v1_hubservice_routes_list]
import com.google.cloud.networkconnectivity.v1.HubServiceClient;
import com.google.cloud.networkconnectivity.v1.Route;
import java.io.IOException;

public class ListRoutes {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String hubId = "example-hub-id";
    String routeTableId = "example-route-table-id";
    listRoutes(projectId, hubId, routeTableId);
  }

  public static void listRoutes(String projectId, String hubId, String routeTableId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (HubServiceClient client = HubServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/global/hubs/%s/routeTables/%s",
              projectId, hubId, routeTableId);

      int count = 0;
      for (Route route : client.listRoutes(parent).iterateAll()) {
        System.out.printf(
            "Route: %s (IP CIDR: %s, State: %s)%n",
            route.getName(), route.getIpCidrRange(), route.getState());
        count++;
      }
      System.out.println("Total routes listed: " + count);
    }
  }
}
// [END networkconnectivity_v1_hubservice_routes_list]