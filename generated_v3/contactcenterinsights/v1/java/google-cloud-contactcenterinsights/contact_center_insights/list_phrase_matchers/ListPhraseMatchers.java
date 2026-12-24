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

// [START contactcenterinsights_v1_contactcenterinsights_phrasematchers_list]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import com.google.cloud.contactcenterinsights.v1.PhraseMatcher;
import java.io.IOException;

public class ListPhraseMatchers {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listPhraseMatchers(projectId, locationId);
  }

  public static void listPhraseMatchers(String projectId, String locationId) throws Exception {
    // Initialize the Contact Center Insights client.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      for (PhraseMatcher phraseMatcher : client.listPhraseMatchers(parent).iterateAll()) {
        System.out.printf("Phrase Matcher Name: %s%n", phraseMatcher.getName());
        System.out.printf("Display Name: %s%n", phraseMatcher.getDisplayName());
        System.out.printf("Type: %s%n", phraseMatcher.getType());
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_phrasematchers_list]