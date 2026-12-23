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

// [START binaryauthorization_v1_binauthzmanagementservicev1_attestor_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Attestor;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.UserOwnedGrafeasNote;
import java.io.IOException;

public class CreateAttestor {

  public static void main(String[] args) throws Exception {
    String attestorId = "example-attestor_id";
    String projectId = "example-project_id";
    String noteId = "example-note_id";
    createAttestor(attestorId, projectId, noteId);
  }

  public static void createAttestor(String attestorId, String projectId, String noteId)
      throws Exception {
    try (BinauthzManagementServiceV1Client client = BinauthzManagementServiceV1Client.create()) {
      String parent = String.format("projects/%s", projectId);
      String noteReference = String.format("projects/%s/notes/%s", projectId, noteId);
      String attestorName = String.format("projects/%s/attestors/%s", projectId, attestorId);

      UserOwnedGrafeasNote userOwnedGrafeasNote =
          UserOwnedGrafeasNote.newBuilder()
              .setNoteReference(noteReference)
              .build();

      Attestor attestor =
          Attestor.newBuilder()
              .setName(attestorName)
              .setDescription("Attestor for container image verification")
              .setUserOwnedGrafeasNote(userOwnedGrafeasNote)
              .build();

      Attestor response = client.createAttestor(parent, attestorId, attestor);
      System.out.println("Attestor created successfully: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the attestor ID is unique or update the existing resource: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateAttestor request failed for attestor "
              + attestorId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: CreateAttestor failed to initialize client for attestor "
              + attestorId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_attestor_create]