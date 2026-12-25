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

package com.google.cloud.filestore.v1;

// [START file_v1_cloudfilestoremanager_restore_instance]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.Instance;
import com.google.cloud.filestore.v1.RestoreInstanceRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RestoreInstance {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    String backupLocationId = "example-backup_location_id";
    String backupId = "example-backup_id";
    String projectId = "example-project_id";
    restoreInstance(locationId, instanceId, backupLocationId, backupId, projectId);
  }

  public static void restoreInstance(
      String locationId,
      String instanceId,
      String backupLocationId,
      String backupId,
      String projectId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      String fileShare = "vol1";
      String sourceBackup =
          String.format(
              "projects/%s/locations/%s/backups/%s", projectId, backupLocationId, backupId);

      RestoreInstanceRequest request =
          RestoreInstanceRequest.newBuilder()
              .setName(name)
              .setFileShare(fileShare)
              .setSourceBackup(sourceBackup)
              .build();

      // RestoreInstance is a long-running operation; wait for it to complete.
      Instance instance = client.restoreInstanceAsync(request).get();
      System.out.println("Restored Filestore instance: " + instance.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: RestoreInstance request failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: Waiting for restore operation failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CloudFilestoreManagerClient: " + e.getMessage());
    }
  }
}
// [END file_v1_cloudfilestoremanager_restore_instance]