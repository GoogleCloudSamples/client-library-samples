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

package com.google.cloud.bigquerydatapolicy.v2beta1;

// [START bigquerydatapolicy_v2beta1_datapolicyservice_test_iam_permissions]
import com.google.cloud.bigquery.datapolicies.v2beta1.DataPolicyServiceClient;
import com.google.iam.v1.TestIamPermissionsRequest;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataPolicyId = "example-data-policy-id";
    testIamPermissions(projectId, locationId, dataPolicyId);
  }

  /** Tests IAM permissions for a BigQuery data policy. */
  public static void testIamPermissions(String projectId, String locationId, String dataPolicyId)
      throws IOException {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      List<String> permissions =
          Arrays.asList("bigquery.dataPolicies.get", "bigquery.dataPolicies.getIamPolicy");
      String resource =
          String.format(
              "projects/%s/locations/%s/dataPolicies/%s", projectId, locationId, dataPolicyId);

      TestIamPermissionsRequest request =
          TestIamPermissionsRequest.newBuilder()
              .setResource(resource)
              .addAllPermissions(permissions)
              .build();

      TestIamPermissionsResponse response = client.testIamPermissions(request);
      System.out.println("Allowed permissions: " + response.getPermissionsList());
    }
  }
}
// [END bigquerydatapolicy_v2beta1_datapolicyservice_test_iam_permissions]