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

// [START spanner_v1_instanceadmin_instancepartition_create]
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import com.google.spanner.admin.instance.v1.InstancePartition;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateInstancePartition {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String instancePartitionId = "example-instance-partition-id";
    String instanceConfigId = "nam3";
    if (args.length >= 4) {
      projectId = args[0];
      instanceId = args[1];
      instancePartitionId = args[2];
      instanceConfigId = args[3];
    }
    createInstancePartition(projectId, instanceId, instancePartitionId, instanceConfigId);
  }

  public static void createInstancePartition(
      String projectId, String instanceId, String instancePartitionId, String instanceConfigId)
      throws IOException, ExecutionException, InterruptedException {
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      String parent = String.format("projects/%s/instances/%s", projectId, instanceId);

      String config = String.format("projects/%s/instanceConfigs/%s", projectId, instanceConfigId);

      InstancePartition instancePartition =
          InstancePartition.newBuilder()
              .setConfig(config)
              .setDisplayName("Sample Instance Partition")
              .setNodeCount(1)
              .build();

      InstancePartition response =
          client
              .createInstancePartitionAsync(parent, instancePartition, instancePartitionId)
              .get();
      System.out.println("Created instance partition: " + response.getName());
    }
  }
}
// [END spanner_v1_instanceadmin_instancepartition_create]