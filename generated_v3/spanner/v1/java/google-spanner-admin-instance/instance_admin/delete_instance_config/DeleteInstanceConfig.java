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

package com.google.cloud.spanner.v1;

// [START spanner_v1_instanceadmin_instanceconfig_delete]
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import java.io.IOException;

public class DeleteInstanceConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceConfigId = "custom-example-instance-config-id";
    deleteInstanceConfig(projectId, instanceConfigId);
  }

  public static void deleteInstanceConfig(String projectId, String instanceConfigId)
      throws Exception {
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      String name = String.format("projects/%s/instanceConfigs/%s", projectId, instanceConfigId);

      // User-managed configurations must not be in use by any Cloud Spanner instances before deletion.
      client.deleteInstanceConfig(name);
      System.out.println("Deleted instance configuration: " + name);
    }
  }
}
// [END spanner_v1_instanceadmin_instanceconfig_delete]