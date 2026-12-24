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

// [START networkmanagement_v1beta1_reachabilityservice_rerun_connectivity_test]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkmanagement.v1beta1.ConnectivityTest;
import com.google.cloud.networkmanagement.v1beta1.ReachabilityServiceClient;
import com.google.cloud.networkmanagement.v1beta1.RerunConnectivityTestRequest;

public class RerunConnectivityTest {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String testId = "example-test-id";
    rerunConnectivityTest(projectId, testId);
  }

  public static void rerunConnectivityTest(String projectId, String testId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ReachabilityServiceClient client = ReachabilityServiceClient.create()) {
      String name =
          String.format("projects/%s/locations/global/connectivityTests/%s", projectId, testId);
      RerunConnectivityTestRequest request =
          RerunConnectivityTestRequest.newBuilder().setName(name).build();

      // RerunConnectivityTest is a long-running operation; wait for it to complete.
      ConnectivityTest response = client.rerunConnectivityTestAsync(request).get();

      System.out.println("Connectivity test rerun completed: " + response.getName());
      System.out.println("Test result: " + response.getReachabilityDetails().getResult());
    } catch (ApiException e) {
      System.err.println(
          "Error: RerunConnectivityTest request failed for test "
              + testId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkmanagement_v1beta1_reachabilityservice_rerun_connectivity_test]