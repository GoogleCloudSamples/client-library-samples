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

// [START migrationcenter_v1_migrationcenter_importdatafiles_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.migrationcenter.v1.ImportDataFile;
import com.google.cloud.migrationcenter.v1.ImportJobName;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import java.io.IOException;

public class ListImportDataFiles {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String importJobId = "example-import_job_id";
    listImportDataFiles(projectId, locationId, importJobId);
  }

  public static void listImportDataFiles(String projectId, String locationId, String importJobId)
      throws Exception {
    // Construct the parent resource path from identifiers
    String parent = ImportJobName.of(projectId, locationId, importJobId).toString();

    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      for (ImportDataFile importDataFile : client.listImportDataFiles(parent).iterateAll()) {
        System.out.println("Import data file: " + importDataFile.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListImportDataFiles request failed for import job "
              + importJobId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END migrationcenter_v1_migrationcenter_importdatafiles_list]