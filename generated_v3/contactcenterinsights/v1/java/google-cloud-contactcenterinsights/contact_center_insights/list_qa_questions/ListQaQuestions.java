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

// [START contactcenterinsights_v1_contactcenterinsights_qaquestions_list]
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ListQaQuestionsRequest;
import com.google.cloud.contactcenterinsights.v1.QaQuestion;
import com.google.cloud.contactcenterinsights.v1.QaScorecardRevisionName;
import java.io.IOException;

public class ListQaQuestions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String qaScorecardId = "example-qa-scorecard-id";
    String qaScorecardRevisionId = "example-qa-scorecard-revision-id";
    listQaQuestions(projectId, locationId, qaScorecardId, qaScorecardRevisionId);
  }

  public static void listQaQuestions(
      String projectId, String locationId, String qaScorecardId, String qaScorecardRevisionId)
      throws IOException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String parent =
          QaScorecardRevisionName.of(
                  projectId, locationId, qaScorecardId, qaScorecardRevisionId)
              .toString();

      ListQaQuestionsRequest request =
          ListQaQuestionsRequest.newBuilder()
              .setParent(parent)
              .build();

      for (QaQuestion question : client.listQaQuestions(request).iterateAll()) {
        System.out.println("Question Name: " + question.getName());
        System.out.println("Order: " + question.getOrder());
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_qaquestions_list]