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

// [START alloydb_v1beta_alloydbadmin_restart_instance]
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.Instance;
import com.google.cloud.alloydb.v1beta.InstanceName;
import com.google.cloud.alloydb.v1beta.RestartInstanceRequest;

public class RestartInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    String instanceId = "example-instance-id";
    restartInstance(projectId, locationId, clusterId, instanceId);
  }

  public static void restartInstance(
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      RestartInstanceRequest request = RestartInstanceRequest.newBuilder().setName(name).build();

      // RestartInstance is a long-running operation; wait for it to complete.
      Instance response = client.restartInstanceAsync(request).get();
      System.out.println("Instance restarted successfully: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_restart_instance]