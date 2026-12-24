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

package com.google.cloud.bigquerydatapolicy.v2;

// [START bigquerydatapolicy_v2_datapolicyservice_add_grantees]
import com.google.cloud.bigquery.datapolicies.v2.AddGranteesRequest;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicy;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicyServiceClient;
import java.io.IOException;

public class AddGrantees {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location_id";
    String dataPolicyId = "example-data_policy_id";
    String projectId = "example-project_id";
    addGrantees(locationId, dataPolicyId, projectId);
  }

  /** Adds a grantee to an existing BigQuery data policy. */
  public static void addGrantees(String locationId, String dataPolicyId, String projectId)
      throws IOException {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String dataPolicy =
          String.format(
              "projects/%s/locations/%s/dataPolicies/%s", projectId, locationId, dataPolicyId);
      String grantee =
          String.format(
              "principal://iam.googleapis.com/projects/-/serviceAccounts/%s@appspot.gserviceaccount.com",
              projectId);

      AddGranteesRequest request =
          AddGranteesRequest.newBuilder()
              .setDataPolicy(dataPolicy)
              .addGrantees(grantee)
              .build();

      DataPolicy response = client.addGrantees(request);
      System.out.println("Data Policy ID: " + response.getDataPolicyId());
      System.out.println("Data Policy Name: " + response.getName());
      System.out.println("Data Policy Type: " + response.getDataPolicyType());
      System.out.println("Grantees: " + response.getGranteesList());
    }
  }
}
// [END bigquerydatapolicy_v2_datapolicyservice_add_grantees]