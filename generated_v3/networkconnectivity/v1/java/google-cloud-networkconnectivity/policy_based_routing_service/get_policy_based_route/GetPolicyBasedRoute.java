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

// [START networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkconnectivity.v1.PolicyBasedRoute;
import com.google.cloud.networkconnectivity.v1.PolicyBasedRoutingServiceClient;
import java.io.IOException;

public class GetPolicyBasedRoute {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String policyBasedRouteId = "example-policy-based-route-id";
    getPolicyBasedRoute(projectId, policyBasedRouteId);
  }

  public static void getPolicyBasedRoute(String projectId, String policyBasedRouteId)
      throws IOException {
    try (PolicyBasedRoutingServiceClient client = PolicyBasedRoutingServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/global/policyBasedRoutes/%s", projectId, policyBasedRouteId);

      PolicyBasedRoute response = client.getPolicyBasedRoute(name);

      System.out.println("Retrieved policy-based route: " + response.getName());
      System.out.println("Network: " + response.getNetwork());
      System.out.println("Priority: " + response.getPriority());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetPolicyBasedRoute request failed for policy-based route %s in project %s: %s",
              policyBasedRouteId, projectId, e.getMessage()));
    }
  }
}
// [END networkconnectivity_v1_policybasedroutingservice_policybasedroute_get]