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

// [START alloydb_v1_alloydbadmin_inject_fault]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.InjectFaultRequest;
import com.google.cloud.alloydb.v1.Instance;
import com.google.cloud.alloydb.v1.InstanceName;

public class InjectFault {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    String instanceId = "example-instance_id";
    injectFault(projectId, locationId, clusterId, instanceId);
  }

  public static void injectFault(
      String projectId, String locationId, String clusterId, String instanceId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String name = InstanceName.of(projectId, locationId, clusterId, instanceId).toString();
      InjectFaultRequest.FaultType faultType = InjectFaultRequest.FaultType.STOP_VM;

      InjectFaultRequest request =
          InjectFaultRequest.newBuilder()
              .setName(name)
              .setFaultType(faultType)
              .build();

      // InjectFault is a long-running operation; wait for it to complete.
      Instance response = client.injectFaultAsync(request).get();
      System.out.println("Fault injected into instance: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_inject_fault]