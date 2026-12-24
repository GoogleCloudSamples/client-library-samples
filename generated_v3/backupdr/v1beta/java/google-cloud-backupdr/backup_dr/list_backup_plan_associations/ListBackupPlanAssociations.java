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

package com.google.cloud.backupdr.v1beta;

// [START backupdr_v1beta_backupdr_backupplanassociations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlanAssociation;
import com.google.cloud.backupdr.v1beta.ListBackupPlanAssociationsRequest;

public class ListBackupPlanAssociations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listBackupPlanAssociations(projectId, locationId);
  }

  public static void listBackupPlanAssociations(String projectId, String locationId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListBackupPlanAssociationsRequest request =
          ListBackupPlanAssociationsRequest.newBuilder().setParent(parent).build();

      for (BackupPlanAssociation association :
          client.listBackupPlanAssociations(request).iterateAll()) {
        System.out.println("Backup Plan Association: " + association.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListBackupPlanAssociations request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END backupdr_v1beta_backupdr_backupplanassociations_list]