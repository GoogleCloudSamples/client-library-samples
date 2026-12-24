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

// [START containeranalysis_v1_grafeas_note_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.NoteName;

public class DeleteNote {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String noteId = "example-note_id";
    deleteNote(projectId, noteId);
  }

  public static void deleteNote(String projectId, String noteId) throws Exception {
    try (GrafeasClient client = GrafeasClient.create()) {
      String name = NoteName.format(projectId, noteId);
      client.deleteNote(name);
      System.out.println("Deleted note: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteNote request failed for note "
              + noteId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END containeranalysis_v1_grafeas_note_delete]