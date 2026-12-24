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

// [START containeranalysis_v1beta1_grafeasv1beta1_notes_list]
import com.google.cloud.devtools.containeranalysis.v1beta1.GrafeasV1Beta1Client;
import io.grafeas.v1beta1.ListNotesRequest;
import io.grafeas.v1beta1.Note;

public class ListNotes {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listNotes(projectId);
  }

  public static void listNotes(String projectId) throws Exception {
    // Initialize the client in a try-with-resources block to handle resource cleanup
    try (GrafeasV1Beta1Client client = GrafeasV1Beta1Client.create()) {
      String parent = String.format("projects/%s", projectId);
      ListNotesRequest request = ListNotesRequest.newBuilder().setParent(parent).build();
      for (Note note : client.listNotes(request).iterateAll()) {
        System.out.println("Note name: " + note.getName());
      }
    }
  }
}
// [END containeranalysis_v1beta1_grafeasv1beta1_notes_list]