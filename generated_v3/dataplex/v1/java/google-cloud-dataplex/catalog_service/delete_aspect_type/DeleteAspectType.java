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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_catalogservice_aspecttype_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataplex.v1.AspectTypeName;
import com.google.cloud.dataplex.v1.CatalogServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteAspectType {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String aspectTypeId = "example-aspect_type_id";
    String projectId = "example-project_id";
    deleteAspectType(locationId, aspectTypeId, projectId);
  }

  public static void deleteAspectType(String locationId, String aspectTypeId, String projectId)
      throws Exception {
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String name = AspectTypeName.of(projectId, locationId, aspectTypeId).toString();

      // DeleteAspectType is a long-running operation; wait for it to complete.
      client.deleteAspectTypeAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Aspect type deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the aspect type exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteAspectType request failed for aspect type "
              + aspectTypeId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the aspect type exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteAspectType request failed for aspect type "
                + aspectTypeId
                + " in project "
                + projectId
                + " location "
                + locationId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteAspectType operation failed for aspect type "
                + aspectTypeId
                + " in project "
                + projectId
                + " location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteAspectType operation was interrupted for aspect type "
              + aspectTypeId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteAspectType operation timed out for aspect type "
              + aspectTypeId
              + " in project "
              + projectId
              + " location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create CatalogServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_catalogservice_aspecttype_delete]