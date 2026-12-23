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

// [START bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_delete]
import com.google.cloud.bigquery.datapolicies.v2beta1.DataPolicyServiceClient;
import java.io.IOException;

public class DeleteDataPolicy {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataPolicyId = "example-data_policy_id";
    String projectId = "example-project_id";
    deleteDataPolicy(locationId, dataPolicyId, projectId);
  }

  public static void deleteDataPolicy(String locationId, String dataPolicyId, String projectId)
      throws Exception {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataPolicies/%s", projectId, locationId, dataPolicyId);
      client.deleteDataPolicy(name);
      System.out.printf("Data policy deleted successfully: %s%n", name);
    }
  }
}
// [END bigquerydatapolicy_v2beta1_datapolicyservice_datapolicy_delete]