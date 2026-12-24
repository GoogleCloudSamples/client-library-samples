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

package com.google.cloud.containeranalysis.v1beta1;

// [START containeranalysis_v1beta1_grafeasv1beta1_notes_batchcreate]
import com.google.cloud.devtools.containeranalysis.v1beta1.GrafeasV1Beta1Client;
import io.grafeas.v1beta1.BatchCreateNotesRequest;
import io.grafeas.v1beta1.BatchCreateNotesResponse;
import io.grafeas.v1beta1.Note;
import io.grafeas.v1beta1.attestation.Authority;
import java.util.HashMap;
import java.util.Map;

public class BatchCreateNotes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String noteId = "example-note-id";
    batchCreateNotes(projectId, noteId);
  }

  public static void batchCreateNotes(String projectId, String noteId) throws Exception {
    try (GrafeasV1Beta1Client client = GrafeasV1Beta1Client.create()) {
      String parent = "projects/" + projectId;

      Note note =
          Note.newBuilder()
              .setShortDescription("Example attestation note")
              .setAttestationAuthority(
                  Authority.newBuilder()
                      .setHint(
                          Authority.Hint.newBuilder()
                              .setHumanReadableName("example-authority")
                              .build())
                      .build())
              .build();

      Map<String, Note> notes = new HashMap<>();
      notes.put(noteId, note);

      BatchCreateNotesRequest request =
          BatchCreateNotesRequest.newBuilder().setParent(parent).putAllNotes(notes).build();

      BatchCreateNotesResponse response = client.batchCreateNotes(request);
      for (Note createdNote : response.getNotesList()) {
        System.out.println("Created note: " + createdNote.getName());
      }
    }
  }
}
// [END containeranalysis_v1beta1_grafeasv1beta1_notes_batchcreate]