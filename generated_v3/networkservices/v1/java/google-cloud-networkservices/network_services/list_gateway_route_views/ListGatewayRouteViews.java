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

// [START networkservices_v1_networkservices_gatewayrouteviews_list]
import com.google.cloud.networkservices.v1.GatewayRouteView;
import com.google.cloud.networkservices.v1.ListGatewayRouteViewsRequest;
import com.google.cloud.networkservices.v1.NetworkServicesClient;

public class ListGatewayRouteViews {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gatewayId = "example-gateway_id";
    listGatewayRouteViews(projectId, locationId, gatewayId);
  }

  public static void listGatewayRouteViews(String projectId, String locationId, String gatewayId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/gateways/%s", projectId, locationId, gatewayId);

      ListGatewayRouteViewsRequest request =
          ListGatewayRouteViewsRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (GatewayRouteView gatewayRouteView :
          client.listGatewayRouteViews(request).iterateAll()) {
        count++;
        System.out.println("Route view: " + gatewayRouteView.getName());
      }
      System.out.println("Listed " + count + " gateway route view(s) for " + parent);
    }
  }
}
// [END networkservices_v1_networkservices_gatewayrouteviews_list]