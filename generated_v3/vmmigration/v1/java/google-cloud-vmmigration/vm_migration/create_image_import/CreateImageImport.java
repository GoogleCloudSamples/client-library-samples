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

// [START vmmigration_v1_vmmigration_imageimport_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.DiskImageTargetDetails;
import com.google.cloud.vmmigration.v1.ImageImport;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateImageImport {

  public static void main(String[] args) throws Exception {
    // Unique identifier for the image import resource.
    String imageImportId = "example-image-import-id";
    // Google Cloud project ID.
    String projectId = "example-project-id";
    // Region where the image import resource resides, such as 'us-central1'.
    String locationId = "example-location-id";
    // ID of an existing TargetProject resource in the project.
    String targetProjectId = "example-target-project-id";
    // Cloud Storage URI to an existing virtual disk image file.
    String cloudStorageUri = "gs://example-bucket/example-disk.vmdk";

    createImageImport(imageImportId, projectId, locationId, targetProjectId, cloudStorageUri);
  }

  public static void createImageImport(
      String imageImportId,
      String projectId,
      String locationId,
      String targetProjectId,
      String cloudStorageUri)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String targetProject =
          String.format(
              "projects/%s/locations/global/targetProjects/%s", projectId, targetProjectId);

      DiskImageTargetDetails diskImageTargetDefaults =
          DiskImageTargetDetails.newBuilder()
              .setImageName("example-imported-image")
              .setTargetProject(targetProject)
              .build();

      ImageImport imageImport =
          ImageImport.newBuilder()
              .setCloudStorageUri(cloudStorageUri)
              .setDiskImageTargetDefaults(diskImageTargetDefaults)
              .build();

      // Submit the image import request and wait for the long-running operation to complete.
      ImageImport response =
          client.createImageImportAsync(parent, imageImport, imageImportId).get();

      System.out.println("Image import completed: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateImageImport request failed for image import "
              + imageImportId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateImageImport operation failed for image import "
              + imageImportId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateImageImport operation was interrupted for image import "
              + imageImportId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END vmmigration_v1_vmmigration_imageimport_create]