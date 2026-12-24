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

// [START networkservices_v1_networkservices_gatewayrouteview_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.GatewayRouteView;
import com.google.cloud.networkservices.v1.GetGatewayRouteViewRequest;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;

public class GetGatewayRouteView {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gatewayId = "example-gateway_id";
    String routeViewId = "example-route_view_id";
    getGatewayRouteView(projectId, locationId, gatewayId, routeViewId);
  }

  public static void getGatewayRouteView(
      String projectId, String locationId, String gatewayId, String routeViewId) throws Exception {
    // Initialize the client that manages network service resources.
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/gateways/%s/routeViews/%s",
              projectId, locationId, gatewayId, routeViewId);

      GetGatewayRouteViewRequest request =
          GetGatewayRouteViewRequest.newBuilder().setName(name).build();

      GatewayRouteView response = client.getGatewayRouteView(request);
      System.out.println("Retrieved GatewayRouteView: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetGatewayRouteView request failed for route view %s in gateway %s in location %s and project %s: %s",
              routeViewId, gatewayId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_networkservices_gatewayrouteview_get]