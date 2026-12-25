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

// [START vmmigration_v1_vmmigration_group_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.vmmigration.v1.GroupName;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String groupId = "example-group_id";
    deleteGroup(projectId, locationId, groupId);
  }

  public static void deleteGroup(String projectId, String locationId, String groupId)
      throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      String name = GroupName.of(projectId, locationId, groupId).toString();

      // DeleteGroup is a long-running operation; wait for it to complete.
      client.deleteGroupAsync(name).get();
      System.out.println("Group deleted: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteGroup request failed for group "
              + groupId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteGroup operation execution failed for group "
              + groupId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: DeleteGroup operation interrupted for group "
              + groupId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create VmMigrationClient: " + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_group_delete]