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

package com.google.cloud.biglake.v1alpha1;

// [START biglake_v1alpha1_metastoreservice_lock_delete]
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import java.io.IOException;

public class DeleteLock {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String lockId = "example-lock-id";
    String projectId = "example-project-id";
    deleteLock(locationId, catalogId, databaseId, lockId, projectId);
  }

  public static void deleteLock(
      String locationId, String catalogId, String databaseId, String lockId, String projectId)
      throws IOException {
    // Construct the lock resource name from resource identifiers.
    String name =
        String.format(
            "projects/%s/locations/%s/catalogs/%s/databases/%s/locks/%s",
            projectId, locationId, catalogId, databaseId, lockId);

    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      client.deleteLock(name);
      System.out.println("Deleted lock: " + name);
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_lock_delete]