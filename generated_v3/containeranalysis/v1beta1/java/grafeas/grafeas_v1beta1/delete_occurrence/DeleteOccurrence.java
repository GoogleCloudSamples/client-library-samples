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

// [START containeranalysis_v1beta1_grafeasv1beta1_occurrence_delete]
import com.google.cloud.devtools.containeranalysis.v1beta1.GrafeasV1Beta1Client;
import io.grafeas.v1beta1.DeleteOccurrenceRequest;
import java.io.IOException;

public class DeleteOccurrence {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String occurrenceId = "example-occurrence-id";
    deleteOccurrence(projectId, occurrenceId);
  }

  public static void deleteOccurrence(String projectId, String occurrenceId) throws IOException {
    // Initialize client with Application Default Credentials
    try (GrafeasV1Beta1Client client = GrafeasV1Beta1Client.create()) {
      String name = String.format("projects/%s/occurrences/%s", projectId, occurrenceId);
      DeleteOccurrenceRequest request =
          DeleteOccurrenceRequest.newBuilder().setName(name).build();

      client.deleteOccurrence(request);
      System.out.println("Occurrence deleted successfully: " + name);
    }
  }
}
// [END containeranalysis_v1beta1_grafeasv1beta1_occurrence_delete]