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

// [START file_v1_cloudfilestoremanager_backups_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.filestore.v1.Backup;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.ListBackupsRequest;
import java.io.IOException;

public class ListBackups {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    listBackups(locationId, projectId);
  }

  public static void listBackups(String locationId, String projectId) throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListBackupsRequest request = ListBackupsRequest.newBuilder().setParent(parent).build();

      for (Backup backup : client.listBackups(request).iterateAll()) {
        System.out.println("Backup name: " + backup.getName());
        System.out.println("Source instance: " + backup.getSourceInstance());
        System.out.println("Capacity (GiB): " + backup.getCapacityGb());
        System.out.println("State: " + backup.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListBackups request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END file_v1_cloudfilestoremanager_backups_list]