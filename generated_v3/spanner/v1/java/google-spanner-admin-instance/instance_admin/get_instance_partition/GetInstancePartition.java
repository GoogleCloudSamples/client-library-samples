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

// [START spanner_v1_instanceadmin_instancepartition_get]
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import com.google.spanner.admin.instance.v1.InstancePartition;
import com.google.spanner.admin.instance.v1.InstancePartitionName;
import java.io.IOException;

public class GetInstancePartition {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String instanceId = "example-instance_id";
    String instancePartitionId = "example-instance_partition_id";
    getInstancePartition(projectId, instanceId, instancePartitionId);
  }

  public static void getInstancePartition(
      String projectId, String instanceId, String instancePartitionId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests. After completing all requests, call the
    // "close" method on the client to safely clean up any remaining background resources.
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      String name =
          InstancePartitionName.of(projectId, instanceId, instancePartitionId).toString();

      InstancePartition instancePartition = client.getInstancePartition(name);

      System.out.println("Instance partition name: " + instancePartition.getName());
      System.out.println("Display name: " + instancePartition.getDisplayName());
      System.out.println("Config: " + instancePartition.getConfig());
      System.out.println("State: " + instancePartition.getState());
    }
  }
}
// [END spanner_v1_instanceadmin_instancepartition_get]