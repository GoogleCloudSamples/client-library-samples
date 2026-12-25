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

package com.google.cloud.bigquery.dataexchange.v1beta1;

// [START analyticshub_v1beta1_analyticshubservice_test_iam_permissions]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.dataexchange.v1beta1.AnalyticsHubServiceClient;
import com.google.iam.v1.TestIamPermissionsRequest;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;

public class TestIamPermissions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataExchangeId = "example-data_exchange_id";
    testIamPermissions(projectId, locationId, dataExchangeId);
  }

  public static void testIamPermissions(String projectId, String locationId, String dataExchangeId)
      throws Exception {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/dataExchanges/%s", projectId, locationId, dataExchangeId);
      String permissions = "analyticshub.dataExchanges.get";

      TestIamPermissionsRequest request =
          TestIamPermissionsRequest.newBuilder()
              .setResource(resource)
              .addPermissions(permissions)
              .build();

      TestIamPermissionsResponse response = client.testIamPermissions(request);

      System.out.println("Allowed permissions:");
      for (String permission : response.getPermissionsList()) {
        System.out.println(permission);
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: TestIamPermissions request failed for data exchange %s in project %s and location %s: %s",
              dataExchangeId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format("Error: Failed to create AnalyticsHubServiceClient: %s", e.getMessage()));
    }
  }
}
// [END analyticshub_v1beta1_analyticshubservice_test_iam_permissions]