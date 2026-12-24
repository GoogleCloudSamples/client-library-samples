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

// [START bigquerydatapolicy_v2_datapolicyservice_iampolicy_get]
import com.google.cloud.bigquery.datapolicies.v2.DataPolicyName;
import com.google.cloud.bigquery.datapolicies.v2.DataPolicyServiceClient;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String dataPolicyId = "example-data-policy-id";
    getIamPolicy(projectId, locationId, dataPolicyId);
  }

  /** Gets the IAM policy for a BigQuery data policy. */
  public static void getIamPolicy(String projectId, String locationId, String dataPolicyId)
      throws IOException {
    // Initialize client that will be used to send requests.
    // This client only needs to be created once, and can be reused for multiple requests.
    try (DataPolicyServiceClient client = DataPolicyServiceClient.create()) {
      String resource = DataPolicyName.of(projectId, locationId, dataPolicyId).toString();
      GetIamPolicyRequest request =
          GetIamPolicyRequest.newBuilder()
              .setResource(resource)
              .build();

      Policy policy = client.getIamPolicy(request);

      System.out.println("Retrieved IAM policy for: " + resource);
      System.out.println("Policy version: " + policy.getVersion());
      System.out.println("Bindings count: " + policy.getBindingsCount());
    }
  }
}
// [END bigquerydatapolicy_v2_datapolicyservice_iampolicy_get]