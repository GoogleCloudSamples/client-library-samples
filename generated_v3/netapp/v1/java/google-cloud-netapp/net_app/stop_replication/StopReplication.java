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

package com.google.cloud.netapp.v1;

// [START netapp_v1_netapp_stop_replication]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Replication;
import com.google.cloud.netapp.v1.ReplicationName;
import com.google.cloud.netapp.v1.StopReplicationRequest;

public class StopReplication {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    String replicationId = "example-replication-id";
    stopReplication(projectId, locationId, volumeId, replicationId);
  }

  /** Stops an active NetApp volume replication relationship. */
  public static void stopReplication(
      String projectId, String locationId, String volumeId, String replicationId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name =
          ReplicationName.of(projectId, locationId, volumeId, replicationId).toString();
      StopReplicationRequest request =
          StopReplicationRequest.newBuilder()
              .setName(name)
              .setForce(true)
              .build();

      // StopReplication initiates a long-running operation; wait for it to complete.
      Replication response = client.stopReplicationAsync(request).get();
      System.out.println("Resource ID: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println(
            "Creation Date: "
                + java.time.Instant.ofEpochSecond(
                    response.getCreateTime().getSeconds(),
                    response.getCreateTime().getNanos()));
      }
      System.out.println("Mirror State: " + response.getMirrorState());
      System.out.println("Role: " + response.getRole());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END netapp_v1_netapp_stop_replication]