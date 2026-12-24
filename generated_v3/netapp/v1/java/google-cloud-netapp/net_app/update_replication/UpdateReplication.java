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

// [START netapp_v1_netapp_replication_update]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Replication;
import com.google.cloud.netapp.v1.ReplicationName;
import com.google.protobuf.FieldMask;

public class UpdateReplication {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String replicationId = "example-replication_id";
    updateReplication(projectId, locationId, volumeId, replicationId);
  }

  /** Updates the description of an existing NetApp volume replication. */
  public static void updateReplication(
      String projectId, String locationId, String volumeId, String replicationId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      Replication replication =
          Replication.newBuilder()
              .setName(
                  ReplicationName.of(projectId, locationId, volumeId, replicationId).toString())
              .setDescription("Updated replication description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Replication response = client.updateReplicationAsync(replication, updateMask).get();
      System.out.println("Replication updated: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Description: " + response.getDescription());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END netapp_v1_netapp_replication_update]