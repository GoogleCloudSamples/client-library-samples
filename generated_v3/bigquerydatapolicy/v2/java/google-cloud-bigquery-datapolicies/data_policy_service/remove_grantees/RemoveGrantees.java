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

// [START bigquerydatapolicy_v2_datapolicyservice_remove_grantees]
import com.google.cloud.bigquery.datapolicies.v2.DataPolicy;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicyServiceClient;
import com.google.cloud.bigquery.datapolicies.v2.RemoveGranteesRequest;
import java.io.IOException;

public class RemoveGrantees {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String dataPolicyId = "example-data-policy-id";
    String projectId = "example-project-id";
    removeGrantees(locationId, dataPolicyId, projectId);
  }

  public static void removeGrantees(String locationId, String dataPolicyId, String projectId)
      throws IOException {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String grantees =
          String.format(
              "principal://iam.googleapis.com/projects/-/serviceAccounts/%s@appspot.gserviceaccount.com",
              projectId);
      String dataPolicy =
          String.format(
              "projects/%s/locations/%s/dataPolicies/%s", projectId, locationId, dataPolicyId);

      RemoveGranteesRequest request =
          RemoveGranteesRequest.newBuilder()
              .setDataPolicy(dataPolicy)
              .addGrantees(grantees)
              .build();

      DataPolicy response = client.removeGrantees(request);
      System.out.println("Removed grantees from data policy: " + response.getName());
    }
  }
}
// [END bigquerydatapolicy_v2_datapolicyservice_remove_grantees]