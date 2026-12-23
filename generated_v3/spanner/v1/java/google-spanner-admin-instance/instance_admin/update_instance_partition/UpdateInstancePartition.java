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

// [START spanner_v1_instanceadmin_instancepartition_update]
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import com.google.protobuf.FieldMask;
import com.google.spanner.admin.instance.v1.InstancePartition;
import com.google.spanner.admin.instance.v1.InstancePartitionName;

public class UpdateInstancePartition {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String instancePartitionId = "example-instance-partition-id";
    updateInstancePartition(projectId, instanceId, instancePartitionId);
  }

  public static void updateInstancePartition(
      String projectId, String instanceId, String instancePartitionId) throws Exception {
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      InstancePartition instancePartition =
          InstancePartition.newBuilder()
              .setName(
                  InstancePartitionName.of(projectId, instanceId, instancePartitionId).toString())
              .setDisplayName("Updated Partition Name")
              .build();
      FieldMask fieldMask = FieldMask.newBuilder().addPaths("display_name").build();

      // Wait for the long-running operation to complete.
      InstancePartition response =
          client.updateInstancePartitionAsync(instancePartition, fieldMask).get();
      System.out.printf("Updated instance partition: %s%n", response.getName());
    }
  }
}
// [END spanner_v1_instanceadmin_instancepartition_update]