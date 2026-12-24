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

// [START netapp_v1_netapp_snapshots_list]
import com.google.cloud.netapp.v1.ListSnapshotsRequest;
import com.google.cloud.netapp.v1.NetAppClient;
import com.google.cloud.netapp.v1.Snapshot;

public class ListSnapshots {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String volumeId = "example-volume_id";
    listSnapshots(projectId, locationId, volumeId);
  }

  public static void listSnapshots(String projectId, String locationId, String volumeId)
      throws Exception {
    // Initialize the client to send requests. Client instances are reusable across requests.
    try (NetAppClient client = NetAppClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/volumes/%s", projectId, locationId, volumeId);
      ListSnapshotsRequest request =
          ListSnapshotsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (Snapshot snapshot : client.listSnapshots(request).iterateAll()) {
        System.out.println("Snapshot name: " + snapshot.getName());
        System.out.println("Snapshot state: " + snapshot.getState());
      }
    }
  }
}
// [END netapp_v1_netapp_snapshots_list]