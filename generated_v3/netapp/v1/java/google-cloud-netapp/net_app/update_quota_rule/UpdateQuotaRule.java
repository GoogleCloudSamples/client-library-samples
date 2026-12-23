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

// [START netapp_v1_netapp_quotarule_update]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.QuotaRule;
import com.google.cloud.netapp.v1.QuotaRuleName;
import com.google.protobuf.FieldMask;

public class UpdateQuotaRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String quotaRuleId = "example-quota_rule_id";
    updateQuotaRule(projectId, locationId, volumeId, quotaRuleId);
  }

  public static void updateQuotaRule(
      String projectId, String locationId, String volumeId, String quotaRuleId) throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      QuotaRule quotaRule =
          QuotaRule.newBuilder()
              .setName(QuotaRuleName.of(projectId, locationId, volumeId, quotaRuleId).toString())
              .setDescription("Updated quota rule description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      QuotaRule response = client.updateQuotaRuleAsync(quotaRule, updateMask).get();
      System.out.println("Updated quota rule: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_quotarule_update]