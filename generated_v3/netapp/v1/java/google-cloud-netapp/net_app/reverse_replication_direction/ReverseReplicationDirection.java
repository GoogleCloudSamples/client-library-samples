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

// [START netapp_v1_netapp_reverse_replication_direction]
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Replication;
import com.google.cloud.netapp.v1.ReplicationName;
import com.google.cloud.netapp.v1.ReverseReplicationDirectionRequest;

public class ReverseReplicationDirection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String replicationId = "example-replication_id";
    reverseReplicationDirection(projectId, locationId, volumeId, replicationId);
  }

  public static void reverseReplicationDirection(
      String projectId, String locationId, String volumeId, String replicationId)
      throws Exception {
    try (NetAppClient client = NetAppClient.create()) {
      String name =
          ReplicationName.of(projectId, locationId, volumeId, replicationId).toString();
      ReverseReplicationDirectionRequest request =
          ReverseReplicationDirectionRequest.newBuilder().setName(name).build();

      // ReverseReplicationDirection is a long-running operation.
      Replication response = client.reverseReplicationDirectionAsync(request).get();
      System.out.println("Reversed replication direction: " + response.getName());
    }
  }
}
// [END netapp_v1_netapp_reverse_replication_direction]