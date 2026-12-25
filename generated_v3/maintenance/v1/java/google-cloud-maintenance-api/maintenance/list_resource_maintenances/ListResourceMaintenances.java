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

package com.google.cloud.maintenance.api.v1;

// [START maintenance_v1_maintenance_resourcemaintenances_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.maintenance.api.v1.ListResourceMaintenancesRequest;
import com.google.cloud.maintenance.api.v1.MaintenanceClient;
import com.google.cloud.maintenance.api.v1.ResourceMaintenance;
import java.io.IOException;

public class ListResourceMaintenances {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listResourceMaintenances(projectId, locationId);
  }

  public static void listResourceMaintenances(String projectId, String locationId)
      throws Exception {
    // Initialize client that will be closed automatically with try-with-resources.
    try (MaintenanceClient client = MaintenanceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListResourceMaintenancesRequest request =
          ListResourceMaintenancesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (ResourceMaintenance element : client.listResourceMaintenances(request).iterateAll()) {
        System.out.println("Resource maintenance: " + element.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListResourceMaintenances request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END maintenance_v1_maintenance_resourcemaintenances_list]