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

package com.google.cloud.vmmigration.v1;

// [START vmmigration_v1_vmmigration_imageimportjobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.ImageImportJob;
import com.google.cloud.vmmigration.v1.VmMigrationClient;

public class ListImageImportJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String imageImportId = "example-image-import-id";
    listImageImportJobs(projectId, locationId, imageImportId);
  }

  public static void listImageImportJobs(String projectId, String locationId, String imageImportId)
      throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/imageImports/%s", projectId, locationId, imageImportId);

      for (ImageImportJob imageImportJob : client.listImageImportJobs(parent).iterateAll()) {
        System.out.println("Image import job: " + imageImportJob.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListImageImportJobs request failed for image import "
              + imageImportId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_imageimportjobs_list]