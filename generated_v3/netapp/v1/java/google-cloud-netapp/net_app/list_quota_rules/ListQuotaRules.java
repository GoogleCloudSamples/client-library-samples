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

// [START netapp_v1_netapp_quotarules_list]
import com.google.cloud.netapp.v1.ListQuotaRulesRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.QuotaRule;
import com.google.cloud.netapp.v1.VolumeName;

public class ListQuotaRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    listQuotaRules(projectId, locationId, volumeId);
  }

  public static void listQuotaRules(String projectId, String locationId, String volumeId)
      throws Exception {
    // Initialize client that will be automatically closed at the end of the block.
    try (NetAppClient client = NetAppClient.create()) {
      String parent = VolumeName.of(projectId, locationId, volumeId).toString();
      ListQuotaRulesRequest request =
          ListQuotaRulesRequest.newBuilder().setParent(parent).build();

      for (QuotaRule quotaRule : client.listQuotaRules(request).iterateAll()) {
        System.out.println("Quota rule name: " + quotaRule.getName());
        System.out.println("Quota rule type: " + quotaRule.getType());
        System.out.println("Disk limit (MiB): " + quotaRule.getDiskLimitMib());
      }
    }
  }
}
// [END netapp_v1_netapp_quotarules_list]