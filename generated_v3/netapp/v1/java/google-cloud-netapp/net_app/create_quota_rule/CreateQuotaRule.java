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

// [START netapp_v1_netapp_quotarule_create]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.QuotaRule;
import com.google.cloud.netapp.v1.VolumeName;

public class CreateQuotaRule {

  public static void main(String[] args) throws Exception {
    String quotaRuleId = "example-quota-rule-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    createQuotaRule(quotaRuleId, projectId, locationId, volumeId);
  }

  /** Creates a quota rule on an existing NetApp volume. */
  public static void createQuotaRule(
      String quotaRuleId, String projectId, String locationId, String volumeId) throws Exception {
    // Initialize the client within a try-with-resources statement for automatic resource cleanup.
    try (NetAppClient client = NetAppClient.create()) {
      String parent = VolumeName.of(projectId, locationId, volumeId).toString();
      QuotaRule quotaRule =
          QuotaRule.newBuilder()
              .setType(QuotaRule.Type.DEFAULT_USER_QUOTA)
              .setDiskLimitMib(1024)
              .build();

      // Initiate the long-running operation and wait for its completion.
      QuotaRule response = client.createQuotaRuleAsync(parent, quotaRule, quotaRuleId).get();

      System.out.println("Quota rule created: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Create time: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Disk limit (MiB): " + response.getDiskLimitMib());
      System.out.println("State: " + response.getState());
      System.out.println("Type: " + response.getType());
    }
  }
}
// [END netapp_v1_netapp_quotarule_create]