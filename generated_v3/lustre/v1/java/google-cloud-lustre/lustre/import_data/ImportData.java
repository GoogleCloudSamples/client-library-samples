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

package com.google.cloud.lustre.v1;

// [START lustre_v1_lustre_import_data]
import com.google.cloud.lustre.v1.GcsPath;
import com.google.cloud.lustre.v1.ImportDataRequest;
import com.google.cloud.lustre.v1.ImportDataResponse;
import com.google.cloud.lustre.v1.LustreClient;
import com.google.cloud.lustre.v1.LustreSettings;

public class ImportData {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String bucketName = "example-bucket";
    importData(projectId, locationId, instanceId, bucketName);
  }

  /** Imports data from a Cloud Storage bucket into a Managed Lustre instance. */
  public static void importData(
      String projectId, String locationId, String instanceId, String bucketName)
      throws Exception {
    LustreSettings settings = LustreSettings.newHttpJsonBuilder().build();
    try (LustreClient client = LustreClient.create(settings)) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      GcsPath gcsPath =
          GcsPath.newBuilder()
              .setUri(String.format("gs://%s/import_data/", bucketName))
              .build();

      ImportDataRequest request =
          ImportDataRequest.newBuilder()
              .setName(name)
              .setGcsPath(gcsPath)
              .build();

      ImportDataResponse response = client.importDataAsync(request).get();
      System.out.printf("Data imported successfully for instance: %s%n", name);
    }
  }
}
// [END lustre_v1_lustre_import_data]