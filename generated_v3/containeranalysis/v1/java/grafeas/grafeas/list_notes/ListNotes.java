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

// [START containeranalysis_v1_grafeas_notes_list]
import com.google.cloud.devtools.containeranalysis.v1.ContainerAnalysisClient;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.Note;
import java.io.IOException;

public class ListNotes {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listNotes(projectId);
  }

  public static void listNotes(String projectId) throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (GrafeasClient client = ContainerAnalysisClient.create().getGrafeasClient()) {
      String parent = String.format("projects/%s", projectId);

      // Retrieve and print all notes associated with the project.
      for (Note note : client.listNotes(parent, "").iterateAll()) {
        System.out.println("Note: " + note.getName());
      }
    }
  }
}
// [END containeranalysis_v1_grafeas_notes_list]