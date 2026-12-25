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

// [START vmmigration_v1_vmmigration_imageimportjob_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.ImageImportJob;
import com.google.cloud.vmmigration.v1.ImageImportJobName;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;

public class GetImageImportJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String imageImportId = "example-image_import_id";
    String imageImportJobId = "example-image_import_job_id";
    getImageImportJob(projectId, locationId, imageImportId, imageImportJobId);
  }

  public static void getImageImportJob(
      String projectId, String locationId, String imageImportId, String imageImportJobId)
      throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String name =
          ImageImportJobName.of(projectId, locationId, imageImportId, imageImportJobId).toString();

      ImageImportJob response = client.getImageImportJob(name);

      System.out.println("Image import job name: " + response.getName());
      System.out.println("State: " + response.getState());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetImageImportJob request failed for image import job "
              + imageImportJobId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_imageimportjob_get]