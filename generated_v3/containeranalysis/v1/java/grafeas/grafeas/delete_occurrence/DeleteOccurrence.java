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

// [START containeranalysis_v1_grafeas_occurrence_delete]
import com.google.api.gax.core.FixedCredentialsProvider;
import com.google.auth.oauth2.GoogleCredentials;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.GrafeasSettings;
import java.io.IOException;

public class DeleteOccurrence {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String occurrenceId = "example-occurrence-id";
    deleteOccurrence(projectId, occurrenceId);
  }

  public static void deleteOccurrence(String projectId, String occurrenceId) throws IOException {
    // Initialize the Grafeas client using Application Default Credentials with cloud-platform scope
    GoogleCredentials credentials =
        GoogleCredentials.getApplicationDefault()
            .createScoped("https://www.googleapis.com/auth/cloud-platform");
    GrafeasSettings settings =
        GrafeasSettings.newBuilder()
            .setCredentialsProvider(FixedCredentialsProvider.create(credentials))
            .build();
    try (GrafeasClient client = GrafeasClient.create(settings)) {
      String name = String.format("projects/%s/occurrences/%s", projectId, occurrenceId);
      client.deleteOccurrence(name);
      System.out.println("Deleted occurrence: " + name);
    }
  }
}
// [END containeranalysis_v1_grafeas_occurrence_delete]