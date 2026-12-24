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

// [START networkconnectivity_v1_policybasedroutingservice_policybasedroutes_list]
import com.google.cloud.networkconnectivity.v1.PolicyBasedRoute;
import com.google.cloud.networkconnectivity.v1.PolicyBasedRoutingServiceClient;
import java.io.IOException;

public class ListPolicyBasedRoutes {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listPolicyBasedRoutes(projectId);
  }

  public static void listPolicyBasedRoutes(String projectId) throws IOException {
    try (PolicyBasedRoutingServiceClient client = PolicyBasedRoutingServiceClient.create()) {
      String parent = String.format("projects/%s/locations/global", projectId);

      for (PolicyBasedRoute route : client.listPolicyBasedRoutes(parent).iterateAll()) {
        System.out.println("Policy-based route: " + route.getName());
      }
    }
  }
}
// [END networkconnectivity_v1_policybasedroutingservice_policybasedroutes_list]