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

// [START bigtable_v2_bigtableinstanceadmin_instance_get]
import com.google.bigtable.admin.v2.Instance;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;

public class GetInstance {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    getInstance(projectId, instanceId);
  }

  public static void getInstance(String projectId, String instanceId) throws IOException {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String name = String.format("projects/%s/instances/%s", projectId, instanceId);

      Instance instance = client.getInstance(name);

      System.out.println("Instance name: " + instance.getName());
      System.out.println("Display name: " + instance.getDisplayName());
      System.out.println("State: " + instance.getState());
      System.out.println("Type: " + instance.getType());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_instance_get]