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

// [START datalineage_v1_lineage_process_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.datacatalog.lineage.v1.LineageClient;
import com.google.cloud.datacatalog.lineage.v1.Origin;
import com.google.cloud.datacatalog.lineage.v1.Process;
import java.io.IOException;

public class CreateProcess {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createProcess(projectId, locationId);
  }

  public static void createProcess(String projectId, String locationId) throws Exception {
    try (LineageClient client = LineageClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Process process =
          Process.newBuilder()
              .setDisplayName("example-process")
              .setOrigin(
                  Origin.newBuilder()
                      .setSourceType(Origin.SourceType.CUSTOM)
                      .setName("custom-integration")
                      .build())
              .build();

      Process response = client.createProcess(parent, process);
      System.out.println("Created process: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateProcess request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize LineageClient: " + e.getMessage());
    }
  }
}
// [END datalineage_v1_lineage_process_create]