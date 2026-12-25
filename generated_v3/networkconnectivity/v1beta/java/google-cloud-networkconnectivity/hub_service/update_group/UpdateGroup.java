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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_hubservice_group_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkconnectivity.v1beta.Group;
import com.google.cloud.networkconnectivity.v1beta.HubServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateGroup {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String hubId = "example-hub-id";
    String groupId = "example-group-id";
    updateGroup(projectId, hubId, groupId);
  }

  public static void updateGroup(String projectId, String hubId, String groupId) throws Exception {
    try (HubServiceClient client = HubServiceClient.create()) {
      Group group =
          Group.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/global/hubs/%s/groups/%s",
                      projectId, hubId, groupId))
              .setDescription("Updated group description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      Group response = client.updateGroupAsync(group, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated group: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateGroup request failed for group %s in hub %s in project %s: %s",
              groupId, hubId, projectId, e.getMessage()));
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: Operation to update group %s in hub %s in project %s failed to complete: %s",
              groupId, hubId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format("Error: Failed to create HubServiceClient: %s", e.getMessage()));
    }
  }
}
// [END networkconnectivity_v1beta_hubservice_group_update]