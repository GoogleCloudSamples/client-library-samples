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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_get]
import com.google.cloud.networkconnectivity.v1.CrossNetworkAutomationServiceClient;
import com.google.cloud.networkconnectivity.v1.ServiceConnectionPolicy;
import com.google.cloud.networkconnectivity.v1.ServiceConnectionPolicyName;
import java.io.IOException;

public class GetServiceConnectionPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serviceConnectionPolicyId = "example-service_connection_policy_id";
    getServiceConnectionPolicy(projectId, locationId, serviceConnectionPolicyId);
  }

  public static void getServiceConnectionPolicy(
      String projectId, String locationId, String serviceConnectionPolicyId) throws IOException {
    try (CrossNetworkAutomationServiceClient client =
        CrossNetworkAutomationServiceClient.create()) {
      String name =
          ServiceConnectionPolicyName.of(projectId, locationId, serviceConnectionPolicyId)
              .toString();

      ServiceConnectionPolicy response = client.getServiceConnectionPolicy(name);
      System.out.println("Service Connection Policy retrieved: " + response.getName());
      System.out.println("Service Class: " + response.getServiceClass());
      System.out.println("Network: " + response.getNetwork());
    }
  }
}
// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_get]