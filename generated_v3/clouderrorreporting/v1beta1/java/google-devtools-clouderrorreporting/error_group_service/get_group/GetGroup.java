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

package com.google.devtools.clouderrorreporting.v1beta1;

// [START clouderrorreporting_v1beta1_errorgroupservice_group_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroup;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroupName;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorGroupServiceClient;
import java.io.IOException;

public class GetGroup {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String groupId = "example-group-id";
    getGroup(projectId, groupId);
  }

  public static void getGroup(String projectId, String groupId) throws IOException {
    try (ErrorGroupServiceClient client = ErrorGroupServiceClient.create()) {
      String groupName = ErrorGroupName.of(projectId, groupId).toString();
      ErrorGroup response = client.getGroup(groupName);

      System.out.println("Retrieved group: " + response.getName());
      System.out.println("Group ID: " + response.getGroupId());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetGroup request failed for group %s in project %s: %s",
              groupId, projectId, e.getMessage()));
    }
  }
}
// [END clouderrorreporting_v1beta1_errorgroupservice_group_get]