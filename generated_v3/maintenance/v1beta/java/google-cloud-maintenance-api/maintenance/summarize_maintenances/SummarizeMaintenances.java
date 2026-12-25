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

package com.google.cloud.maintenance.v1beta;

// [START maintenance_v1beta_maintenance_summarize_maintenances]
import com.google.cloud.maintenance.api.v1beta.MaintenanceClient;
import com.google.cloud.maintenance.api.v1beta.MaintenanceClient.SummarizeMaintenancesPagedResponse;
import com.google.cloud.maintenance.api.v1beta.SummarizeMaintenancesRequest;
import java.io.IOException;

public class SummarizeMaintenances {

  public static void main(String[] args) throws IOException {
    String locationId = "us-central1";
    String projectId = "example-project-id";
    summarizeMaintenances(locationId, projectId);
  }

  /** Summarizes maintenances for the specified project and location. */
  public static void summarizeMaintenances(String locationId, String projectId) throws IOException {
    // Initialize the client in a try-with-resources block to handle resource cleanup.
    try (MaintenanceClient client = MaintenanceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      SummarizeMaintenancesRequest request =
          SummarizeMaintenancesRequest.newBuilder()
              .setParent(parent)
              .build();

      SummarizeMaintenancesPagedResponse response = client.summarizeMaintenances(request);
      int count = 0;
      for (var element : response.iterateAll()) {
        count++;
        System.out.println("Maintenance Name: " + element.getMaintenanceName());
        System.out.println("Category: " + element.getCategory());
        System.out.println("Title: " + element.getTitle());
      }
      System.out.println("Total maintenance summaries: " + count);
    }
  }
}
// [END maintenance_v1beta_maintenance_summarize_maintenances]