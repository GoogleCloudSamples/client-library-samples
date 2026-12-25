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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_failover_instance]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.FailoverInstanceRequest;
import com.google.cloud.alloydb.v1beta.Instance;
import com.google.cloud.alloydb.v1beta.InstanceName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FailoverInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String instanceId = "example-instance_id";
    failoverInstance(projectId, locationId, clusterId, instanceId);
  }

  public static void failoverInstance(
      String projectId, String locationId, String clusterId, String instanceId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      FailoverInstanceRequest request =
          FailoverInstanceRequest.newBuilder()
              .setName(name)
              .build();

      // Long-running operation; wait for the failover operation to complete.
      Instance response = client.failoverInstanceAsync(request).get();
      System.out.println("Failover completed for instance: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_failover_instance]