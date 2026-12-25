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

package com.google.cloud.datacatalog.lineage.v1;

// [START datalineage_v1_lineage_batch_search_link_processes]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.datacatalog.lineage.v1.BatchSearchLinkProcessesRequest;
import com.google.cloud.datacatalog.lineage.v1.LineageClient;
import com.google.cloud.datacatalog.lineage.v1.ProcessLinks;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class BatchSearchLinkProcesses {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String linkId = "example-link_id";
    batchSearchLinkProcesses(projectId, locationId, linkId);
  }

  public static void batchSearchLinkProcesses(String projectId, String locationId, String linkId)
      throws IOException {
    try (LineageClient client = LineageClient.create()) {
      // The Data Lineage API requires a numeric project number in resource paths.
      // If a non-numeric project ID is provided, query the Google Cloud metadata server for the number.
      String project = projectId;
      if (!project.matches("\\d+")) {
        try {
          URL url =
              new URL(
                  "http://metadata.google.internal/computeMetadata/v1/project/numeric-project-id");
          HttpURLConnection connection = (HttpURLConnection) url.openConnection();
          connection.setRequestProperty("Metadata-Flavor", "Google");
          connection.setConnectTimeout(1000);
          connection.setReadTimeout(1000);
          if (connection.getResponseCode() == 200) {
            try (BufferedReader reader =
                new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
              String projectNumber = reader.readLine();
              if (projectNumber != null && !projectNumber.trim().isEmpty()) {
                project = projectNumber.trim();
              }
            }
          }
        } catch (IOException ignored) {
          // Fall back to the original project ID if the metadata server is unavailable.
        }
      }

      String links =
          String.format("projects/%s/locations/%s/links/%s", project, locationId, linkId);
      String parent = String.format("projects/%s/locations/%s", project, locationId);

      BatchSearchLinkProcessesRequest request =
          BatchSearchLinkProcessesRequest.newBuilder()
              .setParent(parent)
              .addLinks(links)
              .build();

      for (ProcessLinks processLinks : client.batchSearchLinkProcesses(request).iterateAll()) {
        System.out.printf("Process: %s%n", processLinks.getProcess());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: BatchSearchLinkProcesses request failed for link "
              + linkId
              + " in project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END datalineage_v1_lineage_batch_search_link_processes]