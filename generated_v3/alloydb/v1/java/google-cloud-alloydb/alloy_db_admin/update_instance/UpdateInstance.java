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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_instance_update]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.Instance;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String instanceId = "example-instance_id";
    updateInstance(projectId, locationId, clusterId, instanceId);
  }

  public static void updateInstance(
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      Instance instance =
          Instance.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/clusters/%s/instances/%s",
                      projectId, locationId, clusterId, instanceId))
              .setDisplayName("Updated Instance Display Name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // Updates the instance and waits for the long-running operation to complete.
      Instance response =
          client.updateInstanceAsync(instance, updateMask).get(10, TimeUnit.MINUTES);
      System.out.println("Updated instance: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_instance_update]