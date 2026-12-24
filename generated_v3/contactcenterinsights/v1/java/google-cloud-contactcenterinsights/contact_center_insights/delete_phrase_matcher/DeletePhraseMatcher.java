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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.PhraseMatcherName;
import java.io.IOException;

public class DeletePhraseMatcher {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String phraseMatcherId = "example-phrase-matcher-id";
    deletePhraseMatcher(projectId, locationId, phraseMatcherId);
  }

  public static void deletePhraseMatcher(
      String projectId, String locationId, String phraseMatcherId) throws Exception {
    // Initialize the client once and reuse across requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String name = PhraseMatcherName.of(projectId, locationId, phraseMatcherId).toString();
      client.deletePhraseMatcher(name);
      System.out.println("Phrase matcher deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the phrase matcher exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeletePhraseMatcher request failed for phrase matcher %s in location %s,"
                  + " project %s: %s",
              phraseMatcherId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_delete]