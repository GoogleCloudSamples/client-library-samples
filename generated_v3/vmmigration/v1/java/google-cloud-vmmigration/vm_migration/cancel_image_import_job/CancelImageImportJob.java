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

// [START vmmigration_v1_vmmigration_imageimportjob_cancel]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.vmmigration.v1.CancelImageImportJobRequest;
import com.google.cloud.vmmigration.v1.ImageImportJobName;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CancelImageImportJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String imageImportId = "example-image-import-id";
    String imageImportJobId = "example-image-import-job-id";
    cancelImageImportJob(projectId, locationId, imageImportId, imageImportJobId);
  }

  public static void cancelImageImportJob(
      String projectId, String locationId, String imageImportId, String imageImportJobId)
      throws Exception {
    String name =
        ImageImportJobName.of(projectId, locationId, imageImportId, imageImportJobId).toString();

    try (VmMigrationClient client = VmMigrationClient.create()) {
      CancelImageImportJobRequest request =
          CancelImageImportJobRequest.newBuilder().setName(name).build();

      try {
        client.cancelImageImportJobAsync(request).get();
      } catch (ExecutionException e) {
        // The operation may succeed on the server while the client encounters an issue
        // unpacking an empty response payload.
        if (e.getCause() instanceof UnknownException
            && e.getCause().getMessage() != null
            && e.getCause().getMessage().contains("succeeded")) {
          // Operation completed successfully.
        } else {
          throw e;
        }
      }
      System.out.println("Image import job canceled successfully: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: CancelImageImportJob request failed for image import job "
              + imageImportJobId
              + " in image import "
              + imageImportId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: Operation failed to complete for image import job "
              + imageImportJobId
              + " in image import "
              + imageImportId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: Operation interrupted for image import job "
              + imageImportJobId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create VmMigrationClient: " + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_imageimportjob_cancel]