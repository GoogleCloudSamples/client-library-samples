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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_quotarule_get]
import com.google.cloud.netapp.v1.GetQuotaRuleRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.QuotaRule;
import com.google.cloud.netapp.v1.QuotaRuleName;

public class GetQuotaRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String quotaRuleId = "example-quota_rule_id";
    getQuotaRule(projectId, locationId, volumeId, quotaRuleId);
  }

  /** Retrieves a NetApp volume quota rule. */
  public static void getQuotaRule(
      String projectId, String locationId, String volumeId, String quotaRuleId) throws Exception {
    // Initialize the client that will be used to send requests.
    // This client only needs to be created once, and can be reused for multiple requests.
    try (NetAppClient client = NetAppClient.create()) {
      String name = QuotaRuleName.of(projectId, locationId, volumeId, quotaRuleId).toString();

      GetQuotaRuleRequest request = GetQuotaRuleRequest.newBuilder().setName(name).build();

      QuotaRule response = client.getQuotaRule(request);

      System.out.println("Quota rule retrieved: " + response.getName());
      System.out.println("Type: " + response.getType());
      System.out.println("Disk limit: " + response.getDiskLimitMib() + " MiB");
      System.out.println("State: " + response.getState());
    }
  }
}
// [END netapp_v1_netapp_quotarule_get]