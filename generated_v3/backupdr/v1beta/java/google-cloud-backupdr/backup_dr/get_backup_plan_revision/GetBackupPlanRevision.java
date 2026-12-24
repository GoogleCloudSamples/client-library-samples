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

// [START backupdr_v1beta_backupdr_backupplanrevision_get]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlanRevision;
import com.google.cloud.backupdr.v1beta.GetBackupPlanRevisionRequest;
import java.io.IOException;

public class GetBackupPlanRevision {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupPlanId = "example-backup-plan-id";
    String revisionId = "example-revision-id";
    getBackupPlanRevision(projectId, locationId, backupPlanId, revisionId);
  }

  /** Retrieves a backup plan revision by project, location, backup plan, and revision ID. */
  public static void getBackupPlanRevision(
      String projectId, String locationId, String backupPlanId, String revisionId)
      throws IOException {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/backupPlans/%s/revisions/%s",
              projectId, locationId, backupPlanId, revisionId);

      GetBackupPlanRevisionRequest request =
          GetBackupPlanRevisionRequest.newBuilder().setName(name).build();

      BackupPlanRevision response = client.getBackupPlanRevision(request);
      System.out.println("Retrieved backup plan revision: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Revision ID: " + response.getRevisionId());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END backupdr_v1beta_backupdr_backupplanrevision_get]