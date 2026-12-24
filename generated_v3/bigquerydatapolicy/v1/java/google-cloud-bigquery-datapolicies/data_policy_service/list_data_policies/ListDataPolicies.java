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

package com.google.cloud.bigquerydatapolicy.v1;

// [START bigquerydatapolicy_v1_datapolicyservice_datapolicies_list]
import com.google.cloud.bigquery.datapolicies.v1.DataPolicy;
import com.google.cloud.bigquery.datapolicies.v1.DataPolicyServiceClient;

public class ListDataPolicies {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    listDataPolicies(locationId, projectId);
  }

  public static void listDataPolicies(String locationId, String projectId) throws Exception {
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (DataPolicy dataPolicy : client.listDataPolicies(parent).iterateAll()) {
        System.out.printf("Data policy: %s%n", dataPolicy.getName());
        System.out.printf("Data policy type: %s%n", dataPolicy.getDataPolicyType());
        System.out.printf("Policy tag: %s%n", dataPolicy.getPolicyTag());
      }
    }
  }
}
// [END bigquerydatapolicy_v1_datapolicyservice_datapolicies_list]