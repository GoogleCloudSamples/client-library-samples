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

// [START containeranalysis_v1_containeranalysis_iampolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.devtools.containeranalysis.v1.ContainerAnalysisClient;
import com.google.iam.v1.Policy;
import io.grafeas.v1.NoteName;

public class GetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String noteId = "example-note-id";
    getIamPolicy(projectId, noteId);
  }

  public static void getIamPolicy(String projectId, String noteId) throws Exception {
    try (ContainerAnalysisClient client = ContainerAnalysisClient.create()) {
      String resource = NoteName.of(projectId, noteId).toString();

      Policy policy = client.getIamPolicy(resource);
      System.out.println("Retrieved IAM policy for note: " + noteId);
      System.out.println("Policy bindings: " + policy.getBindingsList());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetIamPolicy request failed for note "
              + noteId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1_containeranalysis_iampolicy_get]