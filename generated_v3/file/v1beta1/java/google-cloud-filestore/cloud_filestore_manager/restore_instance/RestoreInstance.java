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

// [START file_v1beta1_cloudfilestoremanager_restore_instance]
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.Instance;
import com.google.cloud.filestore.v1beta1.RestoreInstanceRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RestoreInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    String backupId = "example-backup_id";
    String fileShare = "example-file_share";
    restoreInstance(projectId, locationId, instanceId, backupId, fileShare);
  }

  public static void restoreInstance(
      String projectId, String locationId, String instanceId, String backupId, String fileShare)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      String backupLocationId =
          locationId.lastIndexOf('-') > locationId.indexOf('-')
              ? locationId.substring(0, locationId.lastIndexOf('-'))
              : locationId;
      String sourceBackup =
          String.format(
              "projects/%s/locations/%s/backups/%s", projectId, backupLocationId, backupId);

      RestoreInstanceRequest request =
          RestoreInstanceRequest.newBuilder()
              .setName(name)
              .setFileShare(fileShare)
              .setSourceBackup(sourceBackup)
              .build();

      // Initiate the long-running operation to restore the Filestore instance and await completion.
      Instance instance = client.restoreInstanceAsync(request).get();
      System.out.println("Restored Filestore instance: " + instance.getName());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_restore_instance]