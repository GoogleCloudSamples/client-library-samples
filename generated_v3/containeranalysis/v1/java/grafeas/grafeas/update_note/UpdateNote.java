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

package com.google.cloud.containeranalysis.v1;

// [START containeranalysis_v1_grafeas_note_update]
import com.google.protobuf.FieldMask;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.GrafeasSettings;
import io.grafeas.v1.Note;
import io.grafeas.v1.NoteName;
import java.util.Collections;

public class UpdateNote {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String noteId = "example-note_id";
    updateNote(projectId, noteId);
  }

  public static void updateNote(String projectId, String noteId) throws Exception {
    GrafeasSettings settings =
        GrafeasSettings.newBuilder()
            .setCredentialsProvider(
                GrafeasSettings.defaultCredentialsProviderBuilder()
                    .setScopesToApply(
                        Collections.singletonList("https://www.googleapis.com/auth/cloud-platform"))
                    .build())
            .build();
    try (GrafeasClient client = GrafeasClient.create(settings)) {
      String name = NoteName.of(projectId, noteId).toString();
      Note note = Note.newBuilder()
          .setShortDescription("Updated note short description")
          .build();
      FieldMask updateMask = FieldMask.newBuilder()
          .addPaths("short_description")
          .build();

      Note response = client.updateNote(name, note, updateMask);
      System.out.println("Updated note: " + response.getName());
    }
  }
}
// [END containeranalysis_v1_grafeas_note_update]