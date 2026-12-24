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

package com.google.cloud.devtools.containeranalysis.v1;

// [START containeranalysis_v1_containeranalysis_test_iam_permissions]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.devtools.containeranalysis.v1.ContainerAnalysisClient;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String noteId = "example-note-id";
    testIamPermissions(projectId, noteId);
  }

  public static void testIamPermissions(String projectId, String noteId) throws Exception {
    try (ContainerAnalysisClient client = ContainerAnalysisClient.create()) {
      List<String> permissions =
          Arrays.asList(
              "containeranalysis.notes.get",
              "containeranalysis.notes.setIamPolicy");
      String resource = String.format("projects/%s/notes/%s", projectId, noteId);

      TestIamPermissionsResponse response = client.testIamPermissions(resource, permissions);
      System.out.println("Allowed permissions: " + response.getPermissionsList());
    } catch (ApiException e) {
      System.err.println(
          "Error: TestIamPermissions request failed for note "
              + noteId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1_containeranalysis_test_iam_permissions]