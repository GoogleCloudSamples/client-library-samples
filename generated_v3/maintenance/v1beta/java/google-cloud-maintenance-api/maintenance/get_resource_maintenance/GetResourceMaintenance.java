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

package com.google.cloud.maintenance.api.v1beta;

// [START maintenance_v1beta_maintenance_resourcemaintenance_get]
import com.google.cloud.maintenance.api.v1beta.MaintenanceClient;
import com.google.cloud.maintenance.api.v1beta.ResourceMaintenance;
import com.google.cloud.maintenance.api.v1beta.ResourceMaintenanceName;
import java.io.IOException;

public class GetResourceMaintenance {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String resourceMaintenanceId = "example-resource-maintenance-id";
    getResourceMaintenance(projectId, locationId, resourceMaintenanceId);
  }

  /** Retrieves a single resource maintenance event for a project and location. */
  public static void getResourceMaintenance(
      String projectId, String locationId, String resourceMaintenanceId) throws IOException {
    try (MaintenanceClient client = MaintenanceClient.create()) {
      String name =
          ResourceMaintenanceName.of(projectId, locationId, resourceMaintenanceId).toString();
      ResourceMaintenance response = client.getResourceMaintenance(name);
      System.out.println("Resource maintenance name: " + response.getName());
      System.out.println("State: " + response.getState());
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END maintenance_v1beta_maintenance_resourcemaintenance_get]