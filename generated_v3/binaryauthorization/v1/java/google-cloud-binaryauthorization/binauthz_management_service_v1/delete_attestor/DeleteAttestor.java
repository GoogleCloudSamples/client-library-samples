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

package com.google.protos.google.cloud.binaryauthorization.v1;

// [START binaryauthorization_v1_binauthzmanagementservicev1_attestor_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import java.io.IOException;

public class DeleteAttestor {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String attestorId = "example-attestor-id";
    deleteAttestor(projectId, attestorId);
  }

  public static void deleteAttestor(String projectId, String attestorId) throws Exception {
    try (BinauthzManagementServiceV1Client client = BinauthzManagementServiceV1Client.create()) {
      String name = String.format("projects/%s/attestors/%s", projectId, attestorId);

      client.deleteAttestor(name);
      System.out.println("Deleted attestor: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteAttestor request failed for attestor %s in project %s: %s",
              attestorId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create BinauthzManagementServiceV1Client: " + e.getMessage());
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_attestor_delete]