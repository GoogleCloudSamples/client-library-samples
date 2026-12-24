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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_secondaryinstance_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.Instance;
import com.google.cloud.alloydb.v1alpha.stub.AlloyDBAdminStubSettings;
import java.time.Duration;

public class CreateSecondaryInstance {

  public static void main(String[] args) throws Exception {
    String instanceId = "example-instance-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    createSecondaryInstance(instanceId, projectId, locationId, clusterId);
  }

  /** Creates a secondary AlloyDB instance in an existing secondary cluster. */
  public static void createSecondaryInstance(
      String instanceId, String projectId, String locationId, String clusterId) throws Exception {
    AlloyDBAdminStubSettings.Builder stubSettingsBuilder = AlloyDBAdminStubSettings.newBuilder();
    stubSettingsBuilder
        .createSecondaryInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(60))
                    .setTotalTimeoutDuration(Duration.ofMinutes(30))
                    .build()));
    AlloyDBAdminSettings settings = AlloyDBAdminSettings.create(stubSettingsBuilder.build());
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settings)) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      Instance instance =
          Instance.newBuilder()
              .setInstanceType(Instance.InstanceType.SECONDARY)
              .build();

      // Wait for the operation to complete creating the secondary instance.
      Instance response = client.createSecondaryInstanceAsync(parent, instance, instanceId).get();
      System.out.println("Created secondary instance: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Instance type: " + response.getInstanceType());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_secondaryinstance_create]