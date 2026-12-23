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

package com.google.cloud.livestream.v1;

// [START livestream_v1_livestreamservice_pool_update]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.video.livestream.v1.LivestreamServiceClient;
import com.google.cloud.video.livestream.v1.LivestreamServiceSettings;
import com.google.cloud.video.livestream.v1.Pool;
import com.google.cloud.video.livestream.v1.PoolName;
import com.google.protobuf.FieldMask;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class UpdatePool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String poolId = "example-pool-id";
    String networkProjectNumber = "example-network-project-number";
    String networkId = "example-network-id";
    updatePool(projectId, locationId, poolId, networkProjectNumber, networkId);
  }

  /** Updates the network configuration of a Live Stream pool. */
  public static void updatePool(
      String projectId,
      String locationId,
      String poolId,
      String networkProjectNumber,
      String networkId)
      throws Exception {
    LivestreamServiceSettings.Builder settingsBuilder =
        LivestreamServiceSettings.newHttpJsonBuilder();
    settingsBuilder
        .updatePoolOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));

    try (LivestreamServiceClient client =
        LivestreamServiceClient.create(settingsBuilder.build())) {
      // Define the network configuration for VPC peering.
      Pool.NetworkConfig networkConfig =
          Pool.NetworkConfig.newBuilder()
              .setPeeredNetwork(
                  String.format(
                      "projects/%s/global/networks/%s", networkProjectNumber, networkId))
              .build();

      // Define the updated pool configuration.
      Pool pool =
          Pool.newBuilder()
              .setName(PoolName.of(projectId, locationId, poolId).toString())
              .setNetworkConfig(networkConfig)
              .build();

      // Specify the field mask to update only the network configuration.
      FieldMask updateMask = FieldMask.newBuilder().addPaths("network_config").build();

      // Initiate the long-running operation and wait for completion.
      Pool response = client.updatePoolAsync(pool, updateMask).get(15, TimeUnit.MINUTES);
      System.out.println("Updated pool: " + response.getName());
      System.out.println("Peered network: " + response.getNetworkConfig().getPeeredNetwork());
    }
  }
}
// [END livestream_v1_livestreamservice_pool_update]