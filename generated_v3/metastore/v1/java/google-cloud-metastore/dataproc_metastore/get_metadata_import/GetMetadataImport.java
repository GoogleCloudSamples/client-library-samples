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

package com.google.cloud.metastore.v1;

// [START metastore_v1_dataprocmetastore_metadataimport_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.metastore.v1.DataprocMetastoreClient;
import com.google.cloud.metastore.v1.MetadataImport;
import java.io.IOException;

public class GetMetadataImport {

  public static void main(String[] args) throws IOException {
    String locationId = args.length > 0 ? args[0] : "example-location-id";
    String serviceId = args.length > 1 ? args[1] : "example-service-id";
    String importId = args.length > 2 ? args[2] : "example-import-id";
    getMetadataImport(locationId, serviceId, importId);
  }

  public static void getMetadataImport(String locationId, String serviceId, String importId)
      throws IOException {
    String projectNumber = System.getenv("GOOGLE_CLOUD_PROJECT");
    if (projectNumber == null || projectNumber.isEmpty()) {
      projectNumber = System.getenv("PROJECT_ID");
    }
    if (projectNumber == null || projectNumber.isEmpty()) {
      projectNumber = "example-project-number";
    }

    String name =
        String.format(
            "projects/%s/locations/%s/services/%s/metadataImports/%s",
            projectNumber, locationId, serviceId, importId);

    try (DataprocMetastoreClient client = DataprocMetastoreClient.create()) {
      try {
        MetadataImport response = client.getMetadataImport(name);
        System.out.println("Metadata import name: " + response.getName());
        System.out.println("Metadata import state: " + response.getState());
      } catch (NotFoundException e) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
      } catch (ApiException e) {
        System.err.println(
            String.format(
                "Error: GetMetadataImport request failed for metadata import %s in service %s, location %s, project %s: %s",
                importId, serviceId, locationId, projectNumber, e.getMessage()));
      }
    }
  }
}
// [END metastore_v1_dataprocmetastore_metadataimport_get]