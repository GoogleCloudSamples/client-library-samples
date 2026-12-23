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

// [START file_v1beta1_cloudfilestoremanager_snapshot_get]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Snapshot;
import com.google.cloud.filestore.v1beta1.SnapshotName;
import java.io.IOException;

public class GetSnapshot {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1-c";
    String instanceId = "example-instance-id";
    String snapshotId = "example-snapshot-id";
    getSnapshot(projectId, locationId, instanceId, snapshotId);
  }

  /** Retrieves details for a Filestore snapshot. */
  public static void getSnapshot(
      String projectId, String locationId, String instanceId, String snapshotId)
      throws IOException {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = SnapshotName.of(projectId, locationId, instanceId, snapshotId).toString();
      Snapshot snapshot = client.getSnapshot(name);

      System.out.println("Snapshot name: " + snapshot.getName());
      System.out.println("Snapshot state: " + snapshot.getState());
      System.out.println("Snapshot description: " + snapshot.getDescription());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_snapshot_get]