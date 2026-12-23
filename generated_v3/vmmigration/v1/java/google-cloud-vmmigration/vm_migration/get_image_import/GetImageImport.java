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

// [START vmmigration_v1_vmmigration_imageimport_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.GetImageImportRequest;
import com.google.cloud.vmmigration.v1.ImageImport;
import com.google.cloud.vmmigration.v1.ImageImportName;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;

public class GetImageImport {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String imageImportId = "example-image-import-id";
    getImageImport(projectId, locationId, imageImportId);
  }

  public static void getImageImport(String projectId, String locationId, String imageImportId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String name = ImageImportName.of(projectId, locationId, imageImportId).toString();
      GetImageImportRequest request = GetImageImportRequest.newBuilder().setName(name).build();

      ImageImport response = client.getImageImport(request);
      System.out.println("Retrieved image import: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetImageImport request failed for image import "
              + imageImportId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_imageimport_get]