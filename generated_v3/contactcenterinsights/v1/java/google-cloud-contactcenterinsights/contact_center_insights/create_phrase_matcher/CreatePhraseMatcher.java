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

// [START contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ExactMatchConfig;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import com.google.cloud.contactcenterinsights.v1.PhraseMatchRule;
import com.google.cloud.contactcenterinsights.v1.PhraseMatchRuleConfig;
import com.google.cloud.contactcenterinsights.v1.PhraseMatchRuleGroup;
import com.google.cloud.contactcenterinsights.v1.PhraseMatcher;
import java.io.IOException;

public class CreatePhraseMatcher {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    createPhraseMatcher(projectId, locationId);
  }

  public static void createPhraseMatcher(String projectId, String locationId) throws IOException {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      ExactMatchConfig exactMatchConfig = ExactMatchConfig.newBuilder().build();
      PhraseMatchRuleConfig phraseMatchRuleConfig =
          PhraseMatchRuleConfig.newBuilder().setExactMatchConfig(exactMatchConfig).build();

      PhraseMatchRule phraseMatchRule =
          PhraseMatchRule.newBuilder()
              .setQuery("billing question")
              .setConfig(phraseMatchRuleConfig)
              .build();

      PhraseMatchRuleGroup phraseMatchRuleGroup =
          PhraseMatchRuleGroup.newBuilder()
              .setType(PhraseMatchRuleGroup.PhraseMatchRuleGroupType.ALL_OF)
              .addPhraseMatchRules(phraseMatchRule)
              .build();

      PhraseMatcher phraseMatcher =
          PhraseMatcher.newBuilder()
              .setDisplayName("example-phrase-matcher")
              .setType(PhraseMatcher.PhraseMatcherType.ANY_OF)
              .setActive(true)
              .addPhraseMatchRuleGroups(phraseMatchRuleGroup)
              .build();

      PhraseMatcher response = client.createPhraseMatcher(parent, phraseMatcher);
      System.out.println("Created phrase matcher: " + response.getName());
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_phrasematcher_create]