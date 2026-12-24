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

package com.google.cloud.maintenance.v1;

// [START maintenance_v1_maintenance_summarize_maintenances]
import com.google.cloud.maintenance.api.v1.MaintenanceClient;
import com.google.cloud.maintenance.api.v1.MaintenanceClient.SummarizeMaintenancesPagedResponse;
import java.io.IOException;

public class SummarizeMaintenances {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String projectId = "example-project-id";
    summarizeMaintenances(locationId, projectId);
  }

  public static void summarizeMaintenances(String locationId, String projectId) throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (MaintenanceClient client = MaintenanceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      SummarizeMaintenancesPagedResponse response = client.summarizeMaintenances(parent);

      System.out.println("Summarize maintenances completed successfully for: " + parent);
      for (var item : response.iterateAll()) {
        System.out.println("Maintenance: " + item);
      }
    }
  }
}
// [END maintenance_v1_maintenance_summarize_maintenances]