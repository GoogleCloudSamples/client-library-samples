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

// [START backupdr_v1beta_backupdr_fetch_data_source_references_for_resource_type]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.DataSourceReference;
import com.google.cloud.backupdr.v1beta.FetchDataSourceReferencesForResourceTypeRequest;
import java.io.IOException;

public class FetchDataSourceReferencesForResourceType {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    fetchDataSourceReferencesForResourceType(projectId, locationId);
  }

  public static void fetchDataSourceReferencesForResourceType(String projectId, String locationId)
      throws Exception {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);
    // Cloud SQL is the supported resource type for fetching data source references.
    String resourceType = "sqladmin.googleapis.com/Instance";

    try (BackupDRClient client = BackupDRClient.create()) {
      FetchDataSourceReferencesForResourceTypeRequest request =
          FetchDataSourceReferencesForResourceTypeRequest.newBuilder()
              .setParent(parent)
              .setResourceType(resourceType)
              .build();

      int count = 0;
      for (DataSourceReference reference :
          client.fetchDataSourceReferencesForResourceType(request).iterateAll()) {
        System.out.println("Data source reference: " + reference.getName());
        count++;
      }
      System.out.printf("Fetched %d data source reference(s).%n", count);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the location and project exist and are correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: FetchDataSourceReferencesForResourceType request failed for resource type %s"
                  + " in location %s and project %s: %s",
              resourceType, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize BackupDRClient for location %s and project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END backupdr_v1beta_backupdr_fetch_data_source_references_for_resource_type]