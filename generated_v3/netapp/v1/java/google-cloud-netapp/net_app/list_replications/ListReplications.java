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

// [START netapp_v1_netapp_replications_list]
import com.google.cloud.netapp.v1.ListReplicationsRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Replication;

public class ListReplications {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String volumeId = "example-volume-id";
    listReplications(projectId, locationId, volumeId);
  }

  public static void listReplications(String projectId, String locationId, String volumeId)
      throws Exception {
    // Initialize the NetApp client that automatically handles authentication using Application Default Credentials (ADC).
    try (NetAppClient client = NetAppClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/volumes/%s", projectId, locationId, volumeId);

      ListReplicationsRequest request =
          ListReplicationsRequest.newBuilder()
              .setParent(parent)
              .build();

      int count = 0;
      for (Replication replication : client.listReplications(request).iterateAll()) {
        count++;
        System.out.println("Replication name: " + replication.getName());
        System.out.println("Replication state: " + replication.getState());
      }
      System.out.println("Listed " + count + " replication(s) for volume: " + parent);
    }
  }
}
// [END netapp_v1_netapp_replications_list]