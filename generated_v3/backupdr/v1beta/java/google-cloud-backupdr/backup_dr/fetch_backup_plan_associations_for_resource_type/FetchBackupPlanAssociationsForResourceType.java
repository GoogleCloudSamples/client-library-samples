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

// [START backupdr_v1beta_backupdr_fetch_backup_plan_associations_for_resource_type]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.BackupPlanAssociation;
import com.google.cloud.backupdr.v1beta.FetchBackupPlanAssociationsForResourceTypeRequest;
import java.io.IOException;

public class FetchBackupPlanAssociationsForResourceType {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    fetchBackupPlanAssociationsForResourceType(projectId, locationId);
  }

  public static void fetchBackupPlanAssociationsForResourceType(String projectId, String locationId)
      throws Exception {
    // Construct the parent resource path from project and location identifiers
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);
    String resourceType = "compute.googleapis.com/Instance";

    try (BackupDRClient client = BackupDRClient.create()) {
      FetchBackupPlanAssociationsForResourceTypeRequest request =
          FetchBackupPlanAssociationsForResourceTypeRequest.newBuilder()
              .setParent(parent)
              .setResourceType(resourceType)
              .build();

      for (BackupPlanAssociation association :
          client.fetchBackupPlanAssociationsForResourceType(request).iterateAll()) {
        System.out.println("Backup plan association: " + association.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: FetchBackupPlanAssociationsForResourceType request failed for resource type"
                  + " %s in location %s of project %s: %s",
              resourceType, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create BackupDRClient: " + e.getMessage());
    }
  }
}
// [END backupdr_v1beta_backupdr_fetch_backup_plan_associations_for_resource_type]