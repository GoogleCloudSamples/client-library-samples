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

// [START containeranalysis_v1_grafeas_occurrences_batchcreate]
import com.google.protobuf.ByteString;
import io.grafeas.v1.AttestationOccurrence;
import io.grafeas.v1.BatchCreateOccurrencesResponse;
import io.grafeas.v1.GrafeasClient;
import io.grafeas.v1.GrafeasSettings;
import io.grafeas.v1.Occurrence;
import io.grafeas.v1.Signature;
import java.util.Collections;
import java.util.List;

public class BatchCreateOccurrences {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    batchCreateOccurrences(projectId);
  }

  public static void batchCreateOccurrences(String projectId) throws Exception {
    GrafeasSettings settings =
        GrafeasSettings.newBuilder()
            .setCredentialsProvider(
                GrafeasSettings.defaultCredentialsProviderBuilder()
                    .setScopesToApply(
                        Collections.singletonList("https://www.googleapis.com/auth/cloud-platform"))
                    .build())
            .build();
    try (GrafeasClient client = GrafeasClient.create(settings)) {
      String parent = String.format("projects/%s", projectId);
      String noteName = String.format("projects/%s/notes/example-attestation-note-id", projectId);
      String resourceUri =
          String.format(
              "https://gcr.io/%s/example-image@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef",
              projectId);

      AttestationOccurrence attestation =
          AttestationOccurrence.newBuilder()
              .setSerializedPayload(ByteString.copyFromUtf8("example-payload"))
              .addSignatures(
                  Signature.newBuilder()
                      .setSignature(ByteString.copyFromUtf8("example-signature"))
                      .setPublicKeyId("example-key-id")
                      .build())
              .build();

      Occurrence occurrence =
          Occurrence.newBuilder()
              .setResourceUri(resourceUri)
              .setNoteName(noteName)
              .setAttestation(attestation)
              .build();

      List<Occurrence> occurrences = Collections.singletonList(occurrence);

      BatchCreateOccurrencesResponse response = client.batchCreateOccurrences(parent, occurrences);
      for (Occurrence createdOccurrence : response.getOccurrencesList()) {
        System.out.println("Created occurrence: " + createdOccurrence.getName());
      }
    }
  }
}
// [END containeranalysis_v1_grafeas_occurrences_batchcreate]