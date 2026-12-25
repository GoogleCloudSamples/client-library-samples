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

// [START vmmigration_v1_vmmigration_group_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.vmmigration.v1.Group;
import com.google.cloud.vmmigration.v1.VmMigrationClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String groupId = "example-group_id";
    updateGroup(projectId, locationId, groupId);
  }

  public static void updateGroup(String projectId, String locationId, String groupId)
      throws Exception {
    try (VmMigrationClient client = VmMigrationClient.create()) {
      Group group =
          Group.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/groups/%s", projectId, locationId, groupId))
              .setDescription("Updated group description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Group response = client.updateGroupAsync(group, updateMask).get();
      System.out.println("Updated group: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the group exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateGroup request failed for group "
              + groupId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: Operation interrupted while updating group "
              + groupId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateGroup operation failed for group "
              + groupId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create VmMigrationClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END vmmigration_v1_vmmigration_group_update]