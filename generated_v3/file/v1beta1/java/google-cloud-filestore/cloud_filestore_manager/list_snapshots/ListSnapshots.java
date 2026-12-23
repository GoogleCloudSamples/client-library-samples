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

package com.google.cloud.file.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_snapshots_list]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.ListSnapshotsRequest;
import com.google.cloud.filestore.v1beta1.Snapshot;
import java.io.IOException;

public class ListSnapshots {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    listSnapshots(projectId, locationId, instanceId);
  }

  public static void listSnapshots(String projectId, String locationId, String instanceId)
      throws IOException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      ListSnapshotsRequest request = ListSnapshotsRequest.newBuilder().setParent(parent).build();

      for (Snapshot snapshot : client.listSnapshots(request).iterateAll()) {
        System.out.println("Snapshot name: " + snapshot.getName());
        System.out.println("State: " + snapshot.getState());
        System.out.println("Description: " + snapshot.getDescription());
      }
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_snapshots_list]