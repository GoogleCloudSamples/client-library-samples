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

// [START biglake_v1alpha1_metastoreservice_check_lock]
import com.google.cloud.bigquery.biglake.v1alpha1.CheckLockRequest;
import com.google.cloud.bigquery.biglake.v1alpha1.Lock;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;
import java.io.IOException;

public class CheckLock {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String databaseId = "example-database_id";
    String lockId = "example-lock_id";
    String projectId = "example-project_id";
    checkLock(locationId, catalogId, databaseId, lockId, projectId);
  }

  public static void checkLock(
      String locationId, String catalogId, String databaseId, String lockId, String projectId)
      throws IOException {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/databases/%s/locks/%s",
              projectId, locationId, catalogId, databaseId, lockId);

      CheckLockRequest request = CheckLockRequest.newBuilder().setName(name).build();
      Lock response = client.checkLock(request);

      System.out.println("Lock retrieved: " + response.getName());
      System.out.println("Lock state: " + response.getState());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_check_lock]