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

package com.google.cloud.translate.v3beta1;

// [START translate_v3beta1_translationservice_glossary_get]
import com.google.cloud.translate.v3beta1.Glossary;
import com.google.cloud.translate.v3beta1.GlossaryName;
import com.google.cloud.translate.v3beta1.TranslationServiceClient;
import java.io.IOException;

public class GetGlossary {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String glossaryId = "example-glossary-id";
    getGlossary(projectId, locationId, glossaryId);
  }

  public static void getGlossary(String projectId, String locationId, String glossaryId)
      throws IOException {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name = GlossaryName.of(projectId, locationId, glossaryId).toString();
      Glossary response = client.getGlossary(name);

      System.out.printf("Glossary name: %s%n", response.getName());
      System.out.printf("Entry count: %d%n", response.getEntryCount());
      System.out.printf("Input URI: %s%n", response.getInputConfig().getGcsSource().getInputUri());
    }
  }
}
// [END translate_v3beta1_translationservice_glossary_get]