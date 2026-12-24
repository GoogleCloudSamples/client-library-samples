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

// [START alloydb_v1_alloydbadmin_failover_instance]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.FailoverInstanceRequest;
import com.google.cloud.alloydb.v1.Instance;
import com.google.cloud.alloydb.v1.InstanceName;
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
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      FailoverInstanceRequest request =
          FailoverInstanceRequest.newBuilder().setName(name).build();

      // Initiate failover and wait for the long-running operation to complete.
      Instance response = client.failoverInstanceAsync(request).get(15, TimeUnit.MINUTES);
      System.out.println("Failover completed: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_failover_instance]