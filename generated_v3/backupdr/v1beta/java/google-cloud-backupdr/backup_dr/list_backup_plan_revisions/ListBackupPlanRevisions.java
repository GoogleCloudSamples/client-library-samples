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

// [START backupdr_v1beta_backupdr_backupplanrevisions_list]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlanRevision;
import com.google.cloud.backupdr.v1beta.ListBackupPlanRevisionsRequest;
import java.io.IOException;

public class ListBackupPlanRevisions {

  public static void main(String[] args) throws IOException {
    // Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String backupPlanId = "example-backup-plan-id";
    listBackupPlanRevisions(projectId, locationId, backupPlanId);
  }

  // Lists revisions for a target BackupPlan.
  public static void listBackupPlanRevisions(
      String projectId, String locationId, String backupPlanId) throws IOException {
    String parent =
        String.format(
            "projects/%s/locations/%s/backupPlans/%s", projectId, locationId, backupPlanId);

    try (BackupDRClient client = BackupDRClient.create()) {
      ListBackupPlanRevisionsRequest request =
          ListBackupPlanRevisionsRequest.newBuilder().setParent(parent).build();

      for (BackupPlanRevision revision : client.listBackupPlanRevisions(request).iterateAll()) {
        System.out.println("Revision Name: " + revision.getName());
        System.out.println("Revision ID: " + revision.getRevisionId());
        System.out.println("State: " + revision.getState());
        if (revision.hasCreateTime()) {
          System.out.println("Create Time: " + revision.getCreateTime().getSeconds());
        }
      }
    }
  }
}
// [END backupdr_v1beta_backupdr_backupplanrevisions_list]