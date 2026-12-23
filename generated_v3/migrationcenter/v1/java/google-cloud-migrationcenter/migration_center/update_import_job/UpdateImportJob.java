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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_importjob_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.migrationcenter.v1.ImportJob;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateImportJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String importJobId = "example-import_job_id";
    updateImportJob(projectId, locationId, importJobId);
  }

  public static void updateImportJob(String projectId, String locationId, String importJobId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();
      ImportJob importJob =
          ImportJob.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/importJobs/%s", projectId, locationId, importJobId))
              .setDisplayName("updated-import-job")
              .build();

      ImportJob response = client.updateImportJobAsync(importJob, updateMask).get();
      System.out.println("Updated import job: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateImportJob request failed for import job %s in project %s and location %s: %s",
              importJobId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println("Error: UpdateImportJob operation was interrupted: " + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: UpdateImportJob execution failed for import job %s in project %s and location %s: %s",
              importJobId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: MigrationCenterClient creation failed for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END migrationcenter_v1_migrationcenter_importjob_update]