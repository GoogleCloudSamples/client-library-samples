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

package com.google.cloud.networkmanagement.v1;

// [START networkmanagement_v1_reachabilityservice_connectivitytest_get]
import com.google.cloud.networkmanagement.v1.ConnectivityTest;
import com.google.cloud.networkmanagement.v1.ReachabilityServiceClient;
import java.io.IOException;

public class GetConnectivityTest {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String testId = "example-test-id";
    getConnectivityTest(projectId, testId);
  }

  // Gets the details of an existing Connectivity Test.
  public static void getConnectivityTest(String projectId, String testId) throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ReachabilityServiceClient client = ReachabilityServiceClient.create()) {
      String name = String.format("projects/%s/locations/global/connectivityTests/%s", projectId, testId);

      ConnectivityTest connectivityTest = client.getConnectivityTest(name);

      System.out.println("Retrieved connectivity test: " + connectivityTest.getName());
      System.out.println("Description: " + connectivityTest.getDescription());
      System.out.println("Protocol: " + connectivityTest.getProtocol());
    }
  }
}
// [END networkmanagement_v1_reachabilityservice_connectivitytest_get]