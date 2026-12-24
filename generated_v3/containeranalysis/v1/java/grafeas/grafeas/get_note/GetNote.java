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

// [START containeranalysis_v1_grafeas_note_get]
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.GrafeasSettings;
import io.grafeas.v1.Note;
import java.util.Collections;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class GetNote {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String noteId = "example-note_id";
    getNote(projectId, noteId);
  }

  /** Retrieves an existing Grafeas note by project ID and note ID. */
  public static void getNote(String projectId, String noteId) throws Exception {
    GrafeasSettings settings =
        GrafeasSettings.newBuilder()
            .setEndpoint("containeranalysis.googleapis.com:443")
            .setCredentialsProvider(
                GrafeasSettings.defaultCredentialsProviderBuilder()
                    .setScopesToApply(
                        Collections.singletonList("https://www.googleapis.com/auth/cloud-platform"))
                    .build())
            .build();
    try (GrafeasClient client = GrafeasClient.create(settings)) {
      String name = String.format("projects/%s/notes/%s", projectId, noteId);
      Note note = client.getNote(name);
      System.out.println("Note ID: " + note.getName());
      System.out.println("Create Time: " + note.getCreateTime());
      System.out.println("Kind: " + note.getKind());
      System.out.println("Short Description: " + note.getShortDescription());
    }
  }
}
// [END containeranalysis_v1_grafeas_note_get]