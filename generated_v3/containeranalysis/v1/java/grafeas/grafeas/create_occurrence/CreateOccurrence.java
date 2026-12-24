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

package io.grafeas.v1;

// [START containeranalysis_v1_grafeas_occurrence_create]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.ByteString;
import io.grafeas.v1.AttestationOccurrence;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.Occurrence;
import java.io.IOException;

public class CreateOccurrence {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String noteId = "example-note-id";
    createOccurrence(projectId, noteId);
  }

  public static void createOccurrence(String projectId, String noteId) throws Exception {
    try (GrafeasClient client = GrafeasClient.create()) {
      String parent = String.format("projects/%s", projectId);
      String noteName = String.format("projects/%s/notes/%s", projectId, noteId);

      Occurrence occurrence =
          Occurrence.newBuilder()
              .setNoteName(noteName)
              .setResourceUri(
                  "https://gcr.io/gcr-project/image@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef")
              .setAttestation(
                  AttestationOccurrence.newBuilder()
                      .setSerializedPayload(ByteString.copyFromUtf8("example-payload"))
                      .build())
              .build();

      Occurrence response = client.createOccurrence(parent, occurrence);
      System.out.println("Created occurrence: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateOccurrence request failed for note "
              + noteId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize GrafeasClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1_grafeas_occurrence_create]