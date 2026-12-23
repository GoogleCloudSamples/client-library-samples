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

package com.google.cloud.vmmigration.v1;

// [START vmmigration_v1_vmmigration_groups_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.Group;
import com.google.cloud.vmmigration.v1.VmMigrationClient;

public class ListGroups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    listGroups(projectId, locationId);
  }

  public static void listGroups(String projectId, String locationId) throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (Group group : client.listGroups(parent).iterateAll()) {
        System.out.println("Group: " + group.getName());
        System.out.println("Display Name: " + group.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListGroups request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_groups_list]