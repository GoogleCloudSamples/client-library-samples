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

package com.google.cloud.devtools.containeranalysis.v1;

// [START containeranalysis_v1_containeranalysis_export_sbom]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.devtools.containeranalysis.v1.ContainerAnalysisClient;
import com.google.containeranalysis.v1.ExportSBOMRequest;
import com.google.containeranalysis.v1.ExportSBOMResponse;
import java.io.IOException;

public class ExportSbom {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String resourceUrlId = "example-resource-url-id";
    exportSbom(projectId, resourceUrlId);
  }

  public static void exportSbom(String projectId, String resourceUrlId) throws IOException {
    // Initialize the client that sends requests. The client can be reused for multiple calls.
    try (ContainerAnalysisClient client = ContainerAnalysisClient.create()) {
      String name = String.format("projects/%s/resources/%s", projectId, resourceUrlId);
      // Designate Google Cloud Storage as the export target.
      ExportSBOMRequest.CloudStorageLocation cloudStorageLocation =
          ExportSBOMRequest.CloudStorageLocation.newBuilder().build();

      ExportSBOMRequest request =
          ExportSBOMRequest.newBuilder()
              .setName(name)
              .setCloudStorageLocation(cloudStorageLocation)
              .build();

      ExportSBOMResponse response = client.exportSBOM(request);
      System.out.println("Export SBOM discovery occurrence: " + response.getDiscoveryOccurrence());
    } catch (ApiException e) {
      System.err.println(
          "Error: ExportSBOM request failed for resource "
              + resourceUrlId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1_containeranalysis_export_sbom]