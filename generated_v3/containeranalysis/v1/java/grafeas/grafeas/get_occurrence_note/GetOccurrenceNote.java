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

// [START containeranalysis_v1_grafeas_occurrencenote_get]
import com.google.cloud.devtools.containeranalysis.v1.ContainerAnalysisClient;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.Note;
import io.grafeas.v1.OccurrenceName;
import java.io.IOException;

public class GetOccurrenceNote {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String occurrenceId = "example-occurrence-id";
    getOccurrenceNote(projectId, occurrenceId);
  }

  public static void getOccurrenceNote(String projectId, String occurrenceId) throws IOException {
    // Initialize the ContainerAnalysisClient to access the underlying GrafeasClient.
    try (ContainerAnalysisClient client = ContainerAnalysisClient.create()) {
      GrafeasClient grafeasClient = client.getGrafeasClient();
      String name = OccurrenceName.format(projectId, occurrenceId);
      Note note = grafeasClient.getOccurrenceNote(name);
      System.out.println("Occurrence note: " + note.getName());
    }
  }
}
// [END containeranalysis_v1_grafeas_occurrencenote_get]