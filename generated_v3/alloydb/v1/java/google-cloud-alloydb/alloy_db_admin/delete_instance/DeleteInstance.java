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

// [START alloydb_v1_alloydbadmin_instance_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1.InstanceName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.threeten.bp.Duration;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String instanceId = "example-instance_id";
    deleteInstance(projectId, locationId, clusterId, instanceId);
  }

  public static void deleteInstance(
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder
        .deleteInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setTotalTimeout(Duration.ofMinutes(20))
                    .build()));
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String name = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      // Wait for the long-running operation to complete.
      client.deleteInstanceAsync(name).get(20, TimeUnit.MINUTES);
      System.out.printf("Deleted instance: %s%n", name);
    }
  }
}
// [END alloydb_v1_alloydbadmin_instance_delete]