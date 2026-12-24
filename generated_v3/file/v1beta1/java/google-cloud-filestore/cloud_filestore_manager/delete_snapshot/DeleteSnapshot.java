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

package com.google.cloud.filestore.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_snapshot_delete]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;

public class DeleteSnapshot {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String snapshotId = "example-snapshot-id";
    deleteSnapshot(projectId, locationId, instanceId, snapshotId);
  }

  public static void deleteSnapshot(
      String projectId, String locationId, String instanceId, String snapshotId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s/snapshots/%s",
              projectId, locationId, instanceId, snapshotId);
      // Wait for the long-running operation to complete.
      client.deleteSnapshotAsync(name).get();
      System.out.println("Snapshot deleted: " + name);
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_snapshot_delete]