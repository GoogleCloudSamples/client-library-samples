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

package com.google.cloud.clouderrorreporting.v1beta1;

// [START clouderrorreporting_v1beta1_errorgroupservice_group_update]
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroupServiceClient;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroup;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroupName;
import com.google.devtools.clouderrorreporting.v1beta1.ResolutionStatus;
import java.io.IOException;

public class UpdateGroup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String groupId = "example-group-id";
    updateGroup(projectId, groupId);
  }

  public static void updateGroup(String projectId, String groupId) throws IOException {
    try (ErrorGroupServiceClient client = ErrorGroupServiceClient.create()) {
      ErrorGroupName groupName = ErrorGroupName.of(projectId, groupId);

      // Retrieve the existing error group to perform a full replacement update
      ErrorGroup existingGroup = client.getGroup(groupName);

      // Update the desired fields on the retrieved error group
      ErrorGroup group =
          existingGroup.toBuilder()
              .setResolutionStatus(ResolutionStatus.ACKNOWLEDGED)
              .build();

      ErrorGroup response = client.updateGroup(group);
      System.out.println("Group ID: " + response.getGroupId());
      System.out.println("Name: " + response.getName());
      System.out.println("Resolution status: " + response.getResolutionStatus());
    }
  }
}
// [END clouderrorreporting_v1beta1_errorgroupservice_group_update]