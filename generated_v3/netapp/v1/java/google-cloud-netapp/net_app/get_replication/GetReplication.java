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

// [START netapp_v1_netapp_replication_get]
import com.google.cloud.netapp.v1.GetReplicationRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Replication;

public class GetReplication {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    String replicationId = "example-replication_id";
    getReplication(projectId, locationId, volumeId, replicationId);
  }

  public static void getReplication(
      String projectId, String locationId, String volumeId, String replicationId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (NetAppClient client = NetAppClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/volumes/%s/replications/%s",
              projectId, locationId, volumeId, replicationId);

      GetReplicationRequest request = GetReplicationRequest.newBuilder().setName(name).build();

      Replication response = client.getReplication(request);
      System.out.println("Replication name: " + response.getName());
      System.out.println("Replication state: " + response.getState());
      System.out.println("Mirror state: " + response.getMirrorState());
    }
  }
}
// [END netapp_v1_netapp_replication_get]