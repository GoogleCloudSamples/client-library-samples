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

package com.google.cloud.networkmanagement.v1beta1;

// [START networkmanagement_v1beta1_reachabilityservice_connectivitytests_list]
import com.google.cloud.networkmanagement.v1beta1.ConnectivityTest;
import com.google.cloud.networkmanagement.v1beta1.ListConnectivityTestsRequest;
import com.google.cloud.networkmanagement.v1beta1.ReachabilityServiceClient;
import java.io.IOException;

public class ListConnectivityTests {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listConnectivityTests(projectId);
  }

  public static void listConnectivityTests(String projectId) throws Exception {
    try (ReachabilityServiceClient client = ReachabilityServiceClient.create()) {
      String parent = String.format("projects/%s/locations/global", projectId);

      ListConnectivityTestsRequest request =
          ListConnectivityTestsRequest.newBuilder().setParent(parent).build();

      for (ConnectivityTest test : client.listConnectivityTests(request).iterateAll()) {
        System.out.printf("Found Connectivity Test: %s%n", test.getName());
        System.out.printf("Description: %s%n", test.getDescription());
      }
    }
  }
}
// [END networkmanagement_v1beta1_reachabilityservice_connectivitytests_list]