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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_instance_update]
import com.google.bigtable.admin.v2.Instance;
import com.google.bigtable.admin.v2.InstanceName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    updateInstance(projectId, instanceId);
  }

  public static void updateInstance(String projectId, String instanceId) throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String instanceResourceName = InstanceName.of(projectId, instanceId).toString();
      Instance existingInstance = client.getInstance(instanceResourceName);

      // UpdateInstance modifies only display_name and type; clear output-only fields.
      Instance instance =
          existingInstance.toBuilder()
              .clearState()
              .clearCreateTime()
              .clearSatisfiesPzs()
              .clearSatisfiesPzi()
              .setDisplayName(existingInstance.getDisplayName() + " - updated")
              .build();

      Instance response = client.updateInstance(instance);
      System.out.println("Updated instance name: " + response.getName());
      System.out.println("Updated display name: " + response.getDisplayName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_instance_update]