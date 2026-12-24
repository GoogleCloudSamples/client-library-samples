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

// [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicies_list]
import com.google.cloud.networkconnectivity.v1.CrossNetworkAutomationServiceClient;
import com.google.cloud.networkconnectivity.v1.ListServiceConnectionPoliciesRequest;
import com.google.cloud.networkconnectivity.v1.ServiceConnectionPolicy;

public class ListServiceConnectionPolicies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listServiceConnectionPolicies(projectId, locationId);
  }

  public static void listServiceConnectionPolicies(String projectId, String locationId) throws Exception {
    // Initialize the client in a try-with-resources statement to handle auto-closing.
    try (CrossNetworkAutomationServiceClient client = CrossNetworkAutomationServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListServiceConnectionPoliciesRequest request =
          ListServiceConnectionPoliciesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (ServiceConnectionPolicy policy : client.listServiceConnectionPolicies(request).iterateAll()) {
        System.out.println("Service Connection Policy: " + policy.getName());
      }
    }
  }
}
// [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicies_list]