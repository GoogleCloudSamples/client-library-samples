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

// [START bigtable_v2_bigtableinstanceadmin_instance_create]
import com.google.bigtable.admin.v2.Cluster;
import com.google.bigtable.admin.v2.Instance;
import com.google.bigtable.admin.v2.StorageType;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class CreateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    createInstance(projectId, instanceId);
  }

  /** Creates a Cloud Bigtable instance with a single SSD cluster. */
  public static void createInstance(String projectId, String instanceId) throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String parent = "projects/" + projectId;

      Instance instance =
          Instance.newBuilder()
              .setDisplayName("Example Instance")
              .setType(Instance.Type.PRODUCTION)
              .build();

      String clusterId = "example-cluster";
      String location = String.format("projects/%s/locations/us-central1-b", projectId);
      Cluster cluster =
          Cluster.newBuilder()
              .setLocation(location)
              .setServeNodes(1)
              .setDefaultStorageType(StorageType.SSD)
              .build();

      Map<String, Cluster> clusters = new HashMap<>();
      clusters.put(clusterId, cluster);

      // CreateInstance is a long-running operation; wait for the operation to complete.
      Instance response =
          client
              .createInstanceAsync(parent, instanceId, instance, clusters)
              .get(10, TimeUnit.MINUTES);

      System.out.println("Created instance: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_instance_create]