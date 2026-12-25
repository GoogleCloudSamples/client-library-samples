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

package com.google.cloud.bigquery.biglake.v1alpha1;

// [START biglake_v1alpha1_metastoreservice_locks_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.biglake.v1alpha1.DatabaseName;
import com.google.cloud.bigquery.biglake.v1alpha1.Lock;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import java.io.IOException;

public class ListLocks {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String projectId = "example-project_id";
    listLocks(locationId, catalogId, databaseId, projectId);
  }

  public static void listLocks(
      String locationId, String catalogId, String databaseId, String projectId) throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String parent =
          DatabaseName.of(projectId, locationId, catalogId, databaseId).toString();
      for (Lock lock : client.listLocks(parent).iterateAll()) {
        System.out.println("Retrieved lock: " + lock.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListLocks request failed for database "
              + databaseId
              + " in catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create MetastoreServiceClient: " + e.getMessage());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_locks_list]