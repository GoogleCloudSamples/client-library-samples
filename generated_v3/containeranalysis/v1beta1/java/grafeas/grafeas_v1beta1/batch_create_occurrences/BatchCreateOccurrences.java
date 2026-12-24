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

// [START containeranalysis_v1beta1_grafeasv1beta1_occurrences_batchcreate]
import com.google.cloud.devtools.containeranalysis.v1beta1.GrafeasV1Beta1Client;
import io.grafeas.v1beta1.BatchCreateOccurrencesRequest;
import io.grafeas.v1beta1.BatchCreateOccurrencesResponse;
import io.grafeas.v1beta1.Occurrence;
import io.grafeas.v1beta1.Resource;
import io.grafeas.v1beta1.attestation.Attestation;
import io.grafeas.v1beta1.attestation.Details;
import io.grafeas.v1beta1.attestation.PgpSignedAttestation;
import java.util.Collections;
import java.util.List;

public class BatchCreateOccurrences {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String noteId = "example-note_id";
    batchCreateOccurrences(projectId, noteId);
  }

  /** Creates a batch of Container Analysis occurrences for an existing note. */
  public static void batchCreateOccurrences(String projectId, String noteId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (GrafeasV1Beta1Client client = GrafeasV1Beta1Client.create()) {
      String parent = String.format("projects/%s", projectId);
      String noteName = String.format("projects/%s/notes/%s", projectId, noteId);

      Resource resource =
          Resource.newBuilder()
              .setUri(
                  String.format(
                      "https://gcr.io/%s/example-image@sha256:1234567890abcdef1234567890abcdef1234567890abcdef1234567890abcdef",
                      projectId))
              .build();

      PgpSignedAttestation pgpSignedAttestation =
          PgpSignedAttestation.newBuilder()
              .setSignature("example-signature")
              .setContentType(PgpSignedAttestation.ContentType.SIMPLE_SIGNING_JSON)
              .setPgpKeyId("1234567890ABCDEF")
              .build();

      Attestation attestation =
          Attestation.newBuilder().setPgpSignedAttestation(pgpSignedAttestation).build();

      Details attestationDetails = Details.newBuilder().setAttestation(attestation).build();

      Occurrence occurrence =
          Occurrence.newBuilder()
              .setResource(resource)
              .setNoteName(noteName)
              .setAttestation(attestationDetails)
              .build();

      List<Occurrence> occurrences = Collections.singletonList(occurrence);

      BatchCreateOccurrencesRequest request =
          BatchCreateOccurrencesRequest.newBuilder()
              .setParent(parent)
              .addAllOccurrences(occurrences)
              .build();

      BatchCreateOccurrencesResponse response = client.batchCreateOccurrences(request);

      for (Occurrence createdOccurrence : response.getOccurrencesList()) {
        System.out.println("Created occurrence: " + createdOccurrence.getName());
      }
    }
  }
}
// [END containeranalysis_v1beta1_grafeasv1beta1_occurrences_batchcreate]