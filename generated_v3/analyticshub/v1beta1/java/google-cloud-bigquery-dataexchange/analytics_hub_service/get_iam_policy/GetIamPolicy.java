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

// [START analyticshub_v1beta1_analyticshubservice_iampolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.dataexchange.v1beta1.AnalyticsHubServiceClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataExchangeId = "example-data_exchange_id";
    getIamPolicy(projectId, locationId, dataExchangeId);
  }

  public static void getIamPolicy(String projectId, String locationId, String dataExchangeId)
      throws Exception {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/dataExchanges/%s", projectId, locationId, dataExchangeId);

      GetIamPolicyRequest request = GetIamPolicyRequest.newBuilder().setResource(resource).build();
      Policy policy = client.getIamPolicy(request);

      System.out.println("Retrieved IAM policy for: " + resource);
      for (Binding binding : policy.getBindingsList()) {
        System.out.println("Role: " + binding.getRole());
        for (String member : binding.getMembersList()) {
          System.out.println("  Member: " + member);
        }
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: GetIamPolicy request failed for data exchange "
              + dataExchangeId
              + " in location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Client initialization failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END analyticshub_v1beta1_analyticshubservice_iampolicy_get]