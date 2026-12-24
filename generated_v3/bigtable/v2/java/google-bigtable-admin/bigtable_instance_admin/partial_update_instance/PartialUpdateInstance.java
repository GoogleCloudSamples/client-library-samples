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

// [START bigtable_v2_bigtableinstanceadmin_partial_update_instance]
import com.google.bigtable.admin.v2.Instance;
import com.google.bigtable.admin.v2.InstanceName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PartialUpdateInstance {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    partialUpdateInstance(projectId, instanceId);
  }

  public static void partialUpdateInstance(String projectId, String instanceId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BigtableInstanceAdminClient instanceAdminClient =
        BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = instanceAdminClient.getBaseClient();
      Instance instance =
          Instance.newBuilder()
              .setName(InstanceName.of(projectId, instanceId).toString())
              .setDisplayName("example-display-name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Instance updatedInstance =
          client.partialUpdateInstanceAsync(instance, updateMask).get(5, TimeUnit.MINUTES);
      System.out.printf("Updated instance: %s%n", updatedInstance.getName());
      System.out.printf("Display name: %s%n", updatedInstance.getDisplayName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_partial_update_instance]