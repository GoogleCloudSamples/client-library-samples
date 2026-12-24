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

package com.google.cloud.managedkafka.v1;

// [START managedkafka_v1_managedkafka_cluster_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.managedkafka.v1.AccessConfig;
import com.google.cloud.managedkafka.v1.CapacityConfig;
import com.google.cloud.managedkafka.v1.Cluster;
import com.google.cloud.managedkafka.v1.GcpConfig;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.cloud.managedkafka.v1.ManagedKafkaSettings;
import com.google.cloud.managedkafka.v1.NetworkConfig;
import java.time.Duration;

public class CreateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    createCluster(projectId, locationId, clusterId);
  }

  public static void createCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    OperationTimedPollAlgorithm pollingAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(10))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofMinutes(1))
                .setTotalTimeoutDuration(Duration.ofMinutes(30))
                .build());

    ManagedKafkaSettings.Builder settingsBuilder = ManagedKafkaSettings.newBuilder();
    settingsBuilder
        .createClusterOperationSettings()
        .setPollingAlgorithm(pollingAlgorithm);

    try (ManagedKafkaClient client = ManagedKafkaClient.create(settingsBuilder.build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      CapacityConfig capacityConfig =
          CapacityConfig.newBuilder()
              .setVcpuCount(3)
              .setMemoryBytes(3221225472L)
              .build();

      NetworkConfig networkConfig =
          NetworkConfig.newBuilder()
              .setSubnet(
                  String.format(
                      "projects/%s/regions/%s/subnetworks/default", projectId, locationId))
              .build();

      AccessConfig accessConfig =
          AccessConfig.newBuilder()
              .addNetworkConfigs(networkConfig)
              .build();

      GcpConfig gcpConfig =
          GcpConfig.newBuilder()
              .setAccessConfig(accessConfig)
              .build();

      Cluster cluster =
          Cluster.newBuilder()
              .setCapacityConfig(capacityConfig)
              .setGcpConfig(gcpConfig)
              .build();

      // CreateCluster is a long-running operation. Calling get() waits for completion.
      Cluster response = client.createClusterAsync(parent, cluster, clusterId).get();
      System.out.println("Created cluster: " + response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafka_cluster_create]