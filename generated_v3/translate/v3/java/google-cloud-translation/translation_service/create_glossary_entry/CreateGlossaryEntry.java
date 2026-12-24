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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_glossaryentry_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.translate.v3.GlossaryEntry;
import com.google.cloud.translate.v3.GlossaryName;
import com.google.cloud.translate.v3.GlossaryTerm;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;

public class CreateGlossaryEntry {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String glossaryId = "example-glossary-id";
    createGlossaryEntry(projectId, locationId, glossaryId);
  }

  public static void createGlossaryEntry(String projectId, String locationId, String glossaryId) {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String parent = GlossaryName.of(projectId, locationId, glossaryId).toString();

      GlossaryTerm sourceTerm =
          GlossaryTerm.newBuilder()
              .setLanguageCode("en")
              .setText("hello")
              .build();

      GlossaryTerm targetTerm =
          GlossaryTerm.newBuilder()
              .setLanguageCode("es")
              .setText("hola")
              .build();

      GlossaryEntry.GlossaryTermsPair termsPair =
          GlossaryEntry.GlossaryTermsPair.newBuilder()
              .setSourceTerm(sourceTerm)
              .setTargetTerm(targetTerm)
              .build();

      GlossaryEntry glossaryEntry =
          GlossaryEntry.newBuilder()
              .setTermsPair(termsPair)
              .setDescription("Greeting term")
              .build();

      GlossaryEntry response = client.createGlossaryEntry(parent, glossaryEntry);
      System.out.println("Created glossary entry: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateGlossaryEntry request failed for glossary %s in location %s and project %s: %s",
              glossaryId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: TranslationServiceClient creation failed: " + e.getMessage());
    }
  }
}
// [END translate_v3_translationservice_glossaryentry_create]