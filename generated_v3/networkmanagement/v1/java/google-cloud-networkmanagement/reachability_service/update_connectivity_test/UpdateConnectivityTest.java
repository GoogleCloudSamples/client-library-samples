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

// [START networkmanagement_v1_reachabilityservice_connectivitytest_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkmanagement.v1.ConnectivityTest;
import com.google.cloud.networkmanagement.v1.ReachabilityServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateConnectivityTest {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String connectivityTestId = "example-connectivity_test_id";
    updateConnectivityTest(projectId, connectivityTestId);
  }

  public static void updateConnectivityTest(String projectId, String connectivityTestId)
      throws Exception {
    try (ReachabilityServiceClient client = ReachabilityServiceClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();
      ConnectivityTest resource =
          ConnectivityTest.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/global/connectivityTests/%s",
                      projectId, connectivityTestId))
              .setDescription("Updated description for the connectivity test")
              .build();

      // UpdateConnectivityTest starts a long-running operation that returns the updated test
      ConnectivityTest response =
          client.updateConnectivityTestAsync(updateMask, resource).get(5, TimeUnit.MINUTES);

      System.out.println("Updated connectivity test: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateConnectivityTest request failed for test "
              + connectivityTestId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: UpdateConnectivityTest operation failed for test "
                + connectivityTestId
                + " in project "
                + projectId
                + ": "
                + apiException.getMessage());
      } else {
        throw e;
      }
    }
  }
}
// [END networkmanagement_v1_reachabilityservice_connectivitytest_update]