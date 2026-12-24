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

package com.google.cloud.backupdr.v1;

// [START backupdr_v1_backupdr_fetch_data_source_references_for_resource_type]
import com.google.cloud.backupdr.v1.BackupDRClient;
import com.google.cloud.backupdr.v1.BackupDRSettings;
import com.google.cloud.backupdr.v1.DataSourceReference;
import com.google.cloud.backupdr.v1.FetchDataSourceReferencesForResourceTypeRequest;
import java.io.IOException;

public class FetchDataSourceReferencesForResourceType {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String resourceType = "sqladmin.googleapis.com/Instance";
    fetchDataSourceReferencesForResourceType(projectId, locationId, resourceType);
  }

  /** Fetches data source references for a specified Google Cloud resource type. */
  public static void fetchDataSourceReferencesForResourceType(
      String projectId, String locationId, String resourceType) throws IOException {
    // Initialize client using Application Default Credentials over REST/HTTP-JSON
    try (BackupDRClient client =
        BackupDRClient.create(BackupDRSettings.newHttpJsonBuilder().build())) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      FetchDataSourceReferencesForResourceTypeRequest request =
          FetchDataSourceReferencesForResourceTypeRequest.newBuilder()
              .setParent(parent)
              .setResourceType(resourceType)
              .build();

      int count = 0;
      for (DataSourceReference dataSourceReference :
          client.fetchDataSourceReferencesForResourceType(request).iterateAll()) {
        System.out.printf("Data Source Reference: %s%n", dataSourceReference.getName());
        count++;
      }
      if (count == 0) {
        System.out.printf(
            "No data source references found for resource type: %s%n", resourceType);
      }
    }
  }
}
// [END backupdr_v1_backupdr_fetch_data_source_references_for_resource_type]